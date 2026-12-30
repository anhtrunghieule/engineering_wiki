void main() {
    double pi = 3.14;
    double r = Double.parseDouble(IO.readln());
    double c = 2 * r * pi;
    double a = r * r * pi;
    IO.println(String.format("%.2f", c));
    IO.println(String.format("%.2f", a));
}