void main() {
    int a = Integer.parseInt(IO.readln());
    if (a % 400 == 0) {
        IO.println("YES");
    } else if ((a % 4 == 0) && (a % 100 != 0)) {
        IO.println("YES");
    } else {
        IO.println("NO");
    }
}