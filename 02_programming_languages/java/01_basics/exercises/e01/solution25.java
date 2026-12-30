void main() {
    int x = Integer.parseInt(IO.readln());
    double a = Double.parseDouble(IO.readln());
    int t = Integer.parseInt(IO.readln());
    double result = x * a + t;
    IO.println(String.format("%.2f", result));
}