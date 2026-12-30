def biggest_odd_divisor(n):
    if n % 2 == 1:
        return n
    return biggest_odd_divisor(n // 2)

n = int(input())
print(biggest_odd_divisor(n))