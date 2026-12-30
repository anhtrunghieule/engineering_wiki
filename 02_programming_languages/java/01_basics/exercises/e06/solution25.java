void main() {
    double math = Double.parseDouble(IO.readln());
    double science = Double.parseDouble(IO.readln());
    double en = Double.parseDouble(IO.readln());
    double total = math + science + en;
    IO.println(String.format("%.2f", total));
}