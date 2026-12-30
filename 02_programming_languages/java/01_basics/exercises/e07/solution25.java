void main() {
    String[] input = IO.readln().split(" ");
    double a = Double.parseDouble(input[0]);
    double b = Double.parseDouble(input[1]);
    double c = Double.parseDouble(input[2]);
    double P = a + b + c;
    double p = P / 2;
    double S = Math.sqrt(p * (p - a) * (p - b) * (p - c));
    IO.print(String.format("%.2f", P));
    IO.print(" ");
    IO.print(String.format("%.2f", S));
}