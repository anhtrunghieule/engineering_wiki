void main() {
    int x = Integer.parseInt(IO.readln());
    if (x <= 3) {
        IO.println(1);
    } else if (x <= 6) {
        IO.println(2);
    } else if (x <= 9) {
        IO.println(3);
    } else {
        IO.println(4);
    }
}