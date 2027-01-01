void main() {
    String[] input = IO.readln().split(" ");
    long a = Long.parseLong(input[0]);
    long b = Long.parseLong(input[1]);
    long c = b - a;
    double result;
    if (c <= 50) {
        result = c * 1484;
    }
    else if (c <= 100) {
        result = (50 * 1484) + (c- 50) * 1533;
    }
    else if (c <= 200) {
        result = (50 * 1484) + (50 * 1533) + (c - 100) * 1786;
    }
    else if (c <= 300) {
        result = (50 * 1484) + (50 * 1533) + (100 * 1786) + (c - 200) * 2242;
    }
    else if (c <= 400) {
        result = (50 * 1484) + (50 * 1533) + (100 * 1786) + (100 * 2242) + (c - 300) * 2503;
    }
    else {
        result = (50 * 1484) + (50 * 1533) + (100 * 1786) + (100 * 2242) + (100 * 2503) + (c - 400) * 2587;
    }
    long final_result = (long) (result * 1.1);
    IO.println(final_result);
}