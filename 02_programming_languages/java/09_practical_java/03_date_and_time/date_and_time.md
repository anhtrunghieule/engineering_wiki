# Date and Time — java.time

## 1. Why java.time?

Java 8 introduced the modern date/time API. Its main value types distinguish local calendar dates, wall-clock times, instants, offsets and regional time zones. The date/time types are immutable: manipulation methods return new values rather than changing the originals. The standard value types are designed for safe reuse and predictable calculations.

Use a type matching the meaning of your data rather than storing every value as a formatted String. For machine timestamps, preserve information needed to identify an exact instant; a local time alone cannot identify one.

```java
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
```

## 2. Core classes

| Class | Represents | Typical use |
| --- | --- | --- |
| LocalDate | Date without time or zone | Birthdays, deadlines |
| LocalTime | Clock time without date or zone | Daily opening hour |
| LocalDateTime | Date and local clock time without zone/offset | Local appointment before zone is chosen |
| ZonedDateTime | Date/time with regional zone rules and offset | International scheduling |
| OffsetDateTime | Date/time with fixed UTC offset | Offset-bearing API data |
| Instant | A point on the time line | Audit/event timestamps |
| Period | Calendar years, months, days | Calendar age and date spans |
| Duration | Seconds and nanoseconds | Time intervals |
| YearMonth | Year and month | Billing month |
| MonthDay | Month and day without year | Recurring annual date |
| Clock | Source of current instant and zone | Making time-dependent code testable |

### LocalDate

```java
LocalDate date = LocalDate.of(2026, 12, 24);
LocalDate tomorrow = date.plusDays(1);
LocalDate nextMonth = date.plusMonths(1);
IO.println(tomorrow); // 2026-12-25
IO.println(date.getYear());
IO.println(date.getMonth());
IO.println(date.getDayOfMonth());
```

`LocalDate.now()` obtains the current date using a clock. A LocalDate knows calendar rules such as the number of days in a month and leap years. Use plus/minus days, weeks, months, years, and with-methods for calendar operations. Original values remain unchanged.

### LocalTime

```java
LocalTime start = LocalTime.of(9, 30);
LocalTime end = start.plusMinutes(45);
IO.println(end); // 10:15
```

LocalTime represents hour, minute, second, and nanosecond; it does not store a date or time zone. `LocalTime.now()` uses the clock and its zone to determine a local time.

### LocalDateTime

```java
LocalDateTime meeting = LocalDateTime.of(
    LocalDate.of(2026, 12, 24), LocalTime.of(9, 30));
IO.println(meeting.plusHours(2));
```

Useful for local schedules without identifying a globally unique instant. To interpret it as a moment on the timeline, associate a suitable zone or offset.

### ZonedDateTime and OffsetDateTime

```java
ZoneId helsinki = ZoneId.of("Europe/Helsinki");
ZonedDateTime local = ZonedDateTime.of(
    2026, 12, 24, 9, 30, 0, 0, helsinki);
ZonedDateTime utc = local.withZoneSameInstant(ZoneId.of("UTC"));
IO.println(local);
IO.println(utc);
```

A `ZoneId` such as Europe/Helsinki captures regional rules including daylight-saving changes. `withZoneSameInstant` changes the representation while preserving the same point in time. `withZoneSameLocal` instead attempts to keep wall-clock fields, so it may identify a different instant.

```java
OffsetDateTime apiTime = OffsetDateTime.parse("2026-12-24T09:30:00+02:00");
Instant instant = apiTime.toInstant();
```

An OffsetDateTime stores the offset, not a region's changing DST rules. Choose ZonedDateTime when the region's rule history/future changes matter, and Instant or OffsetDateTime according to the requirements of system interfaces and persistence.

### Instant

```java
Instant timestamp = Instant.parse("2026-12-24T07:30:00Z");
long epochSeconds = timestamp.getEpochSecond();
ZonedDateTime localTime = timestamp.atZone(helsinki);
```

An Instant measures time relative to the Java epoch at 1970-01-01T00:00:00Z with second/nanosecond resolution. `Instant.now()` reads the current time. Use Instant to identify events consistently across zones; use monotonic measurement facilities (e.g. System.nanoTime) when the requirement is elapsed performance time independent of wall-clock changes.

### YearMonth and MonthDay

```java
YearMonth billingMonth = YearMonth.of(2028, 2);
IO.println(billingMonth.lengthOfMonth()); // 29
LocalDate lastDate = billingMonth.atEndOfMonth();
MonthDay holiday = MonthDay.of(12, 25);
LocalDate dateInYear = holiday.atYear(2026);
```

YearMonth supports month-based business data without inventing a day. MonthDay represents a recurring month/day without a year.

## 3. Formatting and parsing

Formatting maps a typed value to display text; parsing maps matching text to a typed value. Use `DateTimeFormatter` rather than hand-slicing dates.

```java
DateTimeFormatter display = DateTimeFormatter.ofPattern("dd.MM.uuuu");
LocalDate date = LocalDate.of(2026, 12, 24);
String text = date.format(display);   // 24.12.2026
LocalDate parsed = LocalDate.parse(text, display);
IO.println(parsed);                  // 2026-12-24
```

Common patterns (case-sensitive):

| Symbol | Meaning | Example |
| --- | --- | --- |
| uuuu | Proleptic year | 2026 |
| yyyy | Year-of-era | 2026 |
| MM | Two-digit month | 12 |
| MMMM | Localized month name | December |
| dd | Day of month | 24 |
| HH | 24-hour clock hour | 09 |
| mm | Minute | 30 |
| ss | Second | 05 |
| SSS | Fraction-of-second, three digits | 123 |
| z | Text zone name (where zone available) | EET |
| Z | Offset pattern | +0200 |
| XXX | ISO-style offset | +02:00 |

Do not mix `MM` (month) and `mm` (minute). The course shows yyyy; for strict ISO-style Gregorian parsing, uuuu is often more direct because yyyy represents year-of-era. Pick a locale when displaying localized month or weekday names.

```java
DateTimeFormatter iso = DateTimeFormatter.ISO_LOCAL_DATE;
LocalDate d = LocalDate.parse("2026-12-24", iso);
DateTimeFormatter logFormat =
    DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");
LocalDateTime log = LocalDateTime.parse("2026-12-24 09:30:00", logFormat);
```

DateTimeFormatter instances are immutable and can be shared as constants. The following strict example rejects invalid calendar dates instead of using the default SMART resolution:

```java
DateTimeFormatter strict = DateTimeFormatter.ofPattern("dd.MM.uuuu")
    .withResolverStyle(java.time.format.ResolverStyle.STRICT);

try {
    LocalDate parsed = LocalDate.parse("31.02.2026", strict);
    IO.println(parsed);
} catch (DateTimeParseException e) {
    IO.println("Invalid calendar date.");
}
```

## 4. Calendar spans and elapsed durations

### Period

Use years, months, and days when measuring calendar spans:

```java
LocalDate start = LocalDate.of(2025, 1, 15);
LocalDate end = LocalDate.of(2026, 3, 20);
Period period = Period.between(start, end);
IO.println(period.getYears());  // 1
IO.println(period.getMonths()); // 2
IO.println(period.getDays());   // 5
IO.println(start.plus(Period.ofMonths(2)));
```

Period component getters describe components, not totals in a single unit.

### Duration

Use seconds/nanoseconds for time-based spans:

```java
LocalTime from = LocalTime.of(9, 0);
LocalTime to = LocalTime.of(10, 30);
Duration duration = Duration.between(from, to);
IO.println(duration.toMinutes()); // 90
IO.println(duration.toSeconds()); // 5400
Duration timeout = Duration.ofSeconds(30);
```

For intervals spanning midnight, dates, or time-zone transitions, use appropriate date-time/instant inputs rather than just times of day. A Duration day represents 24 hours; a calendar day in a regional time zone may be shorter or longer during DST transitions.

### ChronoUnit

Use ChronoUnit when a single count of units is needed:

```java
LocalDate start = LocalDate.of(2026, 12, 20);
LocalDate end = LocalDate.of(2026, 12, 24);
long days = ChronoUnit.DAYS.between(start, end);
IO.println(days); // 4
```

ChronoUnit returns the number of complete requested units supported by the temporal values. Choose Period for a calendar breakdown, Duration for elapsed time, and ChronoUnit for a single count.

## 5. Smart date adjustments

TemporalAdjusters supply reusable calendar rules with `with(...)`; the original date remains unchanged.

```java
LocalDate today = LocalDate.of(2026, 12, 24);
LocalDate first = today.with(TemporalAdjusters.firstDayOfMonth());
LocalDate last = today.with(TemporalAdjusters.lastDayOfMonth());
LocalDate nextMonday = today.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
IO.println(first); // 2026-12-01
IO.println(last);  // 2026-12-31
```

| Adjuster | Result |
| --- | --- |
| firstDayOfMonth() | First day of current month |
| lastDayOfMonth() | Final calendar day of current month |
| firstDayOfNextMonth() | First day of following month |
| firstDayOfYear() | First day of current year |
| lastDayOfYear() | Last day of current year |
| next(dayOfWeek) | Next occurrence, excluding today |
| nextOrSame(dayOfWeek) | Today or next occurrence |
| previous(dayOfWeek) | Previous occurrence |
| dayOfWeekInMonth(n, dayOfWeek) | nth occurrence of weekday in a month |

A custom TemporalAdjuster can model domain-specific calendar rules. For example, an adjuster that moves one day forward and then skips weekends:

```java
import java.time.temporal.TemporalAdjuster;

TemporalAdjuster nextWeekday = temporal -> {
    LocalDate date = LocalDate.from(temporal).plusDays(1);
    while (date.getDayOfWeek() == DayOfWeek.SATURDAY
            || date.getDayOfWeek() == DayOfWeek.SUNDAY) {
        date = date.plusDays(1);
    }
    return temporal.with(date);
};
LocalDate result = today.with(nextWeekday);
```

This demonstrates the custom-adjuster concept from the course. Actual business-day calculations may also need holiday calendars.

## 6. Comparison and sorting

LocalDate, LocalTime, LocalDateTime, Instant and other comparable time-point types provide comparison operations. Do not generalize that every java.time type implements Comparable (e.g. Period and Clock do not).

```java
LocalDate a = LocalDate.of(2026, 12, 24);
LocalDate b = LocalDate.of(2026, 12, 25);
IO.println(a.isBefore(b));  // true
IO.println(a.isAfter(b));   // false
IO.println(a.isEqual(b));   // false
IO.println(a.compareTo(b) < 0); // true

ArrayList<LocalDate> dates = new ArrayList<>();
dates.add(b);
dates.add(a);
dates.sort(java.util.Comparator.naturalOrder());
```

For date-times of different zones, compare the intended timeline positions (e.g., underlying Instant values) when the question is which event occurs first.

## 7. Legacy interoperability

Existing systems may use java.util.Date, Calendar, or java.sql.Timestamp. Convert at boundaries rather than mixing date models throughout application code.

```java
Instant now = Instant.now();
java.util.Date oldDate = java.util.Date.from(now);
Instant recovered = oldDate.toInstant();

java.util.GregorianCalendar calendar =
    java.util.GregorianCalendar.from(now.atZone(ZoneId.of("Europe/Helsinki")));
ZonedDateTime zoned = calendar.toZonedDateTime();

java.sql.Timestamp sqlTimestamp = java.sql.Timestamp.from(now);
Instant sqlInstant = sqlTimestamp.toInstant();
```

Precision and zone information may differ among types. Date represents milliseconds; Instant also supports nanoseconds. Choose conversion semantics deliberately. In ordinary class-based source files, import or qualify types as needed; java.sql is outside java.base.

## 8. Clock and deterministic code

Calling now() everywhere makes date-dependent business behaviour harder to test. Pass a Clock into code that needs the current moment.

```java
LocalDate dueDate(Clock clock) {
    return LocalDate.now(clock).plusDays(14);
}

void main() {
    Clock real = Clock.system(ZoneId.of("Europe/Helsinki"));
    Clock fixed = Clock.fixed(
        Instant.parse("2026-12-24T12:00:00Z"),
        ZoneId.of("Europe/Helsinki")
    );
    IO.println(dueDate(fixed)); // 2027-01-07
}
```

In production, pass an appropriate system clock. In tests, pass a fixed one so results are repeatable. Clock controls the source of the instant and the zone used for local representations.

## 9. Quick reference

| Requirement | API |
| --- | --- |
| Calendar date | LocalDate.of / now / parse |
| Daily time | LocalTime |
| Local date + time | LocalDateTime |
| Region-aware appointment | ZonedDateTime with ZoneId |
| Machine timestamp | Instant |
| Parse/format | DateTimeFormatter |
| Calendar amount | Period.between |
| Elapsed time | Duration.between |
| Total complete units | ChronoUnit.DAYS.between, etc. |
| Next weekday or month boundary | TemporalAdjusters |
| Testable time source | Clock.fixed / Clock.system |

## Sources

- TAMK PL1: [Dates](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-05/05_-_Dates/).
- Java 25: [java.time package](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/time/package-summary.html), [Java SE 25 API](https://docs.oracle.com/en/java/javase/25/docs/api/index.html).
