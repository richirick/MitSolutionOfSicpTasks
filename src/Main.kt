/*-------------------------MIT SICP TASKS----------------------------*/



//fun sqrt1(x: Double): Double {
//    fun square(y: Double) = y * y
//
//    fun goodEnough(guess: Double): Boolean {
//        return abs(square(guess) - x) < 0.001
//    }
//
//    fun improve(guess: Double): Double {
//        return (guess + x / guess) / 2
//    }
//
//    fun newIf(
//        predicate: Boolean,
//        thenAction: () -> Double,
//        elseAction: () -> Double
//    ): Double {
//        return if (predicate) thenAction() else elseAction()
//    }
//
//    tailrec fun sqrtIter(guess: Double): Double {
//        return newIf(
//            predicate = goodEnough(guess),
//            thenAction = { guess },
//            elseAction = { sqrtIter(improve(guess)) }
//        )
//    }
//
//    return sqrtIter(1.0)
//}
//
//fun main() {
//    println(sqrt1(9.0)) // ~3.00009...
//}

//fun fib(n: Int): Int {
//    return fibIter(1, 0, n)
//}
//
//fun fibIter(a: Int, b: Int, count: Int): Int {
//    if (count == 0) {
//        return b
//    } else {
//        return fibIter(a + b, a, count - 1)
//    }
//}
//fun f(n: Int): Int {
//    if (n < 3) return n
//    return f1(0, 1, 2, n - 2)
//}
//fun f1(a: Int, b: Int, c: Int, n: Int): Int {
//    return if (n == 0) {
//         c
//    } else {
//        f1(b, c,a + b + c, n - 1)
//    }
//}

//fun p(n: Int): Int {
//    return p1(n, n / 2)
//}
//
//fun p1(row: Int, col: Int): Int {
//    if (row == 0 || row == col) {
//        return 1
//    }
//    return p1(row - 1, col - 1) + p1(row - 1, col)
//}

//fun fib(n: Int): Int {
//    fun fibIter(a: Int, b: Int, count: Int): Int {
//       return if (count == 0) {
//            a
//        } else {
//            fibIter(b, a + b, count - 1)
//        }
//    }
//    return fibIter(0, 1, n)
//}
//fun phi(): Double {
//    return ((sqrt(5.0) + 1) / 2)
//}
//fun psi(): Double {
//    return ((sqrt(5.0) - 1) / 2)
//}
//fun fibForm(n: Double): Double {
//    return (pow(phi(), n) - pow(psi(), n)) / sqrt(5.0)
//}
//fun round(x: Double): Int {
//    return Math.floor(x + 0.5).toInt()
//}
//fun main() {
//    println(fib(10))
//    println(round(fibForm(10.0)))
////    println(p(5))
////    println(f(5))
//
////    println(fib(10))
//}

//fun cube(x: Int): Int{
//    return x * x * x
//}
//fun p(x: Int): Int {
//    return (3 * x) - (cube(x) * 4)
//}
//fun sine(angle: Double): Int {
//    var count = 0
//    if (abs(angle) <= 0.1) {
//        return angle.roundToInt()
//    }
//    count++
//    return p(sine(angle / 3))
//}
//fun expt(b: Int, n: Int): Int {
//    return exptIter(b, n, 1)
//}
//
//fun exptIter(b: Int, counter: Int, product: Int): Int {
//    if (counter == 0) {
//        return product
//    } else {
//        return exptIter(b, counter - 1, b * product)
//    }
//}
//fun square(x: Int): Int {
//    return x * x
//}
////итеративный вызов
//fun fastExpt(b: Int, n: Int): Int {
//    return iterExpt(b, n, 1)
//}
//fun iterExpt(b: Int, n: Int, counter: Int): Int {
//    return if (n == 0) {
//        counter
//    } else if (n % 2 == 0) {
//        iterExpt(square(b), n / 2, counter)
//    } else {
//        iterExpt(b, n - 1, counter * b)
//    }
//}

//fun def(a: Int, b: Int): Int {
//    return if (b == 0) {
//        0
//    } else {
//        a + (a * (b - 1))
//    }
//}

//fun double(n: Int): Int {
//    return n + n
//}
//fun halve(n: Int): Int {
//    return n / 2
//}
/*
tailrec делает функцию итеративной, предотвращает StackOverFlow
 */
//Упражнение 1.17.
//tailrec fun iterDouble(b: Int, n: Int): Int {
//    tailrec fun fastDouble(b: Int, n: Int, acc: Int): Int {
//         if (n == 0) {
//             return acc
//         } else if (n % 2 == 0) {
//             return fastDouble(double(b), halve(n), acc)
//         } else {
//             return fastDouble(b, n - 1, acc + b)
//         }
//     }
//    return fastDouble(b, n, 0)
//}
//
//fun square(x: Int): Int {
//    return x * x
//}
////итеративный вызов
//fun fastExpt(b: Int, n: Int): Int {
//    return iterExpt(b, n, 1)
//}
//tailrec fun iterExpt(b: Int, n: Int, counter: Int): Int {
//    return if (n == 0) {
//        counter
//    } else if (n % 2 == 0) {
//        iterExpt(square(b), n / 2, counter)
//    } else {
//        iterExpt(b, n - 1, counter * b)
//    }
//}

//1.18
//tailrec fun antMultiple(n: Int, b: Int): Int {
//    tailrec fun multiple(n: Int, b: Int, acc: Int): Int {
//       return if (n == 0) {
//           acc
//        } else if (n % 2 == 0) {
//           multiple(n / 2, b * 2, acc)
//        } else multiple(n - 1, b, acc + b)
//    }
//     return multiple(n, b, 0)
//
//tailrec fun newIf(
//    predicate: Boolean,
//    thenAction: () -> Int,
//    elseAction: () -> Int
//): Int {
//    return if (predicate) thenAction() else elseAction()
//}
//tailrec fun gcd(a: Int, b: Int, i: Int): Int {
//
//    return newIf(b == 0,
//        { println(i)
//            a },{ gcd(b, (a % b), i + 1) })
////    var count = 0
////    if (b == 0) {
////        println(i)
////        return a
////    } else {
////        count++
////        return gcd(b, (a % b), i + count)
////    }
//}
//fun fib(n: Int): Int {
//    return fibIter(1, 0, 0, 1, n)
//}
//
//tailrec fun fibIter(a: Int, b: Int, p: Int, q: Int, count: Int): Int {
//    if (count == 0) {return b}
//    if (count % 2 == 0) {
//        return fibIter(a, b,
//            p * p + q * q,
//            q * p + q * (p + q),
//            count / 2)
//    }
//    return fibIter((b * q) + (a * q) + (a * p),
//        (b * p) + (a * q),
//        p, q, count - 1)
//}

//fun main() {
//    println(gcd(206, 40, 0))
////    println(fib(10))
////    println(antMultiple(5, 10))
////    println(def(5, 5))
////    println(fastExpt(5, 5))
////    println(sine(12.15))
//}

//fun smalDiv(n: Int): Int {
//    if (n < 2) return n
//    return findDiv(n, 2)
//}
//
//fun findDiv(n: Int, testDiv: Int): Int {
//    if (testDiv * testDiv > n) {
//        return n
//    }
//    if (n % testDiv == 0) {
//        return testDiv
//    } else {
//        return findDiv(n, testDiv + 1)
//    }
//}

//fun main() {
////    println(expmod(45, 6, 5))
////    println(expmod(2, 5, 10))
////    println(expmod(3, 7, 11))
////    println(fastPrime(3, 7))
////    println(fastPrime(45, 7))
////    println(fastPrime(561, 10))
//    println(smalDiv(19999))
//}
//fun square(n: Int) = n * n
//fun expmod(base: Int, exp: Int, m: Int): Int {
//    if (exp == 0) {
//        return 1
//    }
//    if (exp % 2 == 0) {
//        return square(expmod(base, exp / 2, m)) % m
//    } else {
//        return (base * expmod(base, exp - 1, m)) % m
//    }
//}
//fun expmod(base: Int, exp: Int, m: Int): Int {
//    if (exp == 0) {
//        return 1 % m
//    }
//    val half = expmod(base, exp / 2, m)
//    return if (exp % 2 == 0) {
//
//        (half * half) % m
//    } else {
////        (base * expmod(base, exp - 1, m)) % m
//        (half * half % m) * base
//    }
//}

//import kotlin.random.Random
//
//fun ferTest(n: Int): Boolean {
//    fun tryIt(a: Int): Boolean {
//        return expmod(a, n, n) == a
//    }
//    return tryIt(Random.nextInt(1, n))
//}
//tailrec fun fastPrime(n: Int, times: Int = if (n < 10000) 1 else 5): Boolean {
//    if (times == 0) {
//        return true
//    }
//    return if (ferTest(n)) {
//        fastPrime(n, times - 1)
//    } else {
//        false
//    }
//}
//
//
//
//fun smalDiv(n: Int): Int {
//    if (n < 2) return n
//    return findDiv(n, 2)
//}
//
//tailrec fun findDiv(n: Int, testDiv: Int): Int {
//    if (testDiv * testDiv > n) {
//        return n
//    }
//    if (n % testDiv == 0) {
//        return testDiv
//    } else {
//        return findDiv(n, testDiv + 1)
//    }
//}
//fun nextDivisor(d: Int): Int {
//    return if (d == 2) 3 else d + 2
//}
//tailrec fun findDivOptimized(n: Int, testDiv: Int): Int {
//    if (testDiv * testDiv > n) {
//        return n
//    }
//    if (n % testDiv == 0) {
//        return testDiv
//    } else {
//        return findDivOptimized(n, nextDivisor(testDiv))
//    }
//}
//
//fun smalDivOptimized(n: Int): Int {
//    if (n < 2) return n
//    return findDivOptimized(n, 2)
//}
////fun isPrime(n: Int): Boolean {
////    return smalDiv(n) == n
////}
//
//fun expmod(base: Int, exp: Int, m: Int): Int {
//    if (exp == 0) return 1 % m
//    val half = expmod(base, exp / 2, m).toLong()
//    val res = (half * half) % m
//    return if (exp % 2 == 0) res.toInt() else (res * base).toInt() % m
//}
//
//fun isPrime(n: Int, iterations: Int = 5): Boolean {
//    if (n <= 1) return false
//    if (n <= 3) return true
//    if (n % 2 == 0) return false
//
//    // Представим n - 1 как d * 2^s
//    var d = n - 1
//    var s = 0
//    while (d % 2 == 0) {
//        d /= 2
//        s++
//    }
//
//    // Проверяем несколько случайных a
//    for (i in 0 until iterations) {
//        var a = 2 + Random.nextInt(n - 3)
//        var x = expmod(a, d, n)
//
//        if (x == 1 || x == n - 1) continue
//
//        var prime = false
//        for (r in 1..s) {
//            x = (x * x) % n
//            if (x == n - 1) {
//                prime = true
//                break
//            }
//        }
//
//        if (!prime) {
//            return false
//        }
//    }
//
//    return true
//}
//
//fun isPrimeOptimized(n: Int): Boolean {
//    return smalDivOptimized(n) == n
//}
//
//fun timedPrimeTest(n: Int, isPrimeFunc: (Int) -> Boolean): Pair<Boolean, Long> {
//    val starTime = System.nanoTime()
//    val prime = isPrimeFunc(n)
//    val totalTime = System.nanoTime() - starTime
//    if (prime) {
//        println("$n : ${totalTime / 1000} мкс")
//    }
//    return Pair(prime, totalTime)
//}
//
////fun searchForPrimes(start: Int, end: Int, count: Int = 3) {
////    var found = 0
////    var n = if (start % 2 == 0) start + 1 else start
////    while (found < count && n <= end) {
////        if (isPrime(n)) {
////            timedPrimeTest(n, { isPrime(n) })
////            found++
////        }
////        n += 2
////    }
////}
//fun comparePerformance(n: Int) {
//    println("Проверяем число: $n")
////    val (result1, time1) = timedPrimeTest(n) { isPrime(it) }
////    val (result2, time2) = timedPrimeTest(n) { isPrimeOptimized(it) }
//    val (result3, time3) = timedPrimeTest(n) { fastPrime(it, 10) }
//
////    println("Оригинал: ${time1 / 1_000} мкс")
////    println("Оптимизированная версия: ${time2 / 1_000} мкс")
////    println("Ускорение: ${"%.2f".format(time1.toDouble() / time2)}x")
//    println("FastPrime: ${time3 / 1_000} мкс")
////    println("Ускорение: ${"%.2f".format(time2.toDouble() / time3)}x")
//    println("----------------------------")
//}
//
//fun isCarmichael(n: Int): Boolean {
//    // Число должно быть составным
//    if (isPrime(n)) return false
//
//    // Проверяем для всех a от 1 до n-1
//    for (a in 1 until n) {
//        val lhs = expmod(a, n, n)
//        val rhs = a % n
//        if (lhs != rhs) {
//            return false
//        }
//    }
//
//    return true
//}

//fun main() {
////    val testNumbers = listOf(1009, 1013, 1019, 10007, 10009, 10037, 100003, 100019, 100043, 1000003, 1000033, 1000037)
//
////    for (n in testNumbers) {
////        comparePerformance(n)
////    }
////    val kN = intArrayOf(561, 1105, 1729, 2465, 2821, 6601)
////    for (i in kN.indices) {
////        println(isCarmichael(kN[i]))
////    }
//    val primes = listOf(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31)
//    val carmichaelNumbers = listOf(561, 1105, 1729, 2465)
//
//    println("Проверка простых чисел:")
//    for (n in primes) {
//        println("Число $n: ${millerRabinTest(n)}")
//    }
//
//    println("\nПроверка чисел Кармайкла:")
//    for (n in carmichaelNumbers) {
//        println("Число $n: ${millerRabinTest(n)}")
//    }
//
//    // Проверка на составное число, не Кармайкла
//    println("\nПроверка составного числа (15): ${millerRabinTest(15)}")
//}

//fun main() {
//    val primes = listOf(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31)
//    val carmichael = listOf(561, 1105, 1729)
//
//    println("Тест Миллера–Рабина: проверка простых чисел")
//    for (p in primes) {
//        println("Число $p: ${isPrime(p)}")
//    }
//
//    println("\nТест Миллера–Рабина: проверка чисел Кармайкла")
//    for (c in carmichael) {
//        println("Число $c: ${isPrime(c)}")
//    }
//
//    println("\nТест Миллера–Рабина: проверка составного числа 15")
//    println("Число 15: ${isPrime(15)}")
//}
//
//fun expmodWithCheck(base: Int, exp: Int, m: Int): Int {
//    if (exp == 0) return 1
//
//    val half = expmodWithCheck(base, exp / 2, m)
//
//    // Если мы получаем нетривиальный корень из 1
//    if (half != 1 && half != m - 1 && (half * half) % m == 1) {
//        return 0 // сигнализируем об этом
//    }
//
//    return if (exp % 2 == 0) {
//        (half * half) % m
//    } else {
//        (base.toInt() * half) % m
//    }
//}
//fun millerRabinTest(n: Int): Boolean {
//    if (n <= 1) return false
//    if (n == 2) return true
//    if (n % 2 == 0) return false // чётные числа — составные
//
//    // Проверяем a от 2 до n - 1
//    for (a in 2..n - 1) {
//        val result = expmodWithCheck(a, n - 1, n)
//        if (result == 0 || result != 1) {
//            return false // тест не пройден → число составное
//        }
//    }
//
//    return true // вероятно, простое
//}

fun sumInt(a: Int, b: Int): Int {
    return if (a > b) {
        0
    } else {
        a + sumInt(a + 1, b)
    }
}
fun cube(a: Double): Double {
    return a * a * a
}
fun sumCube(a: Double, b: Double): Double {
    return (if (a > b) {
        0
    } else {
        cube(a) + sumCube(a + 1, b)
    }).toDouble()
}
//fun piSum(a: Int, b: Int): Double {
//    return if (a > b) {
//        0.0
//    } else {
//        1.0 / (a * (a + 2)) + piSum(a + 4, b)
//    }
//}

fun sum(term:(Double) -> Double, a: Double, next:(Double) -> Double, b: Double): Double {
    tailrec fun iter(a: Double, result: Double): Double {
        return if (a > b) {
            result
        } else {
            iter(next(a), result + term(a))
        }
    }

    return iter(a, 0.0)

//    return if (a > b) {
//        0.0
//    } else {
//        term(a) + sum(term, next(a), next, b)
//    }
}
//fun inc(n: Double): Double {
//    return n + 1
//}
fun sumCubes(a: Double, b: Double): Double {
    return sum(::cube, a, ::inc, b)
}
//fun sumCubes(a: Int, b: Int): Int {
//    return sum({ cube(it) }, a, { inc(it) }, b)
//}
fun identity(x: Double): Double = x.toDouble()
fun sumIntegers(a: Double, b: Double) = sum(::identity, a, ::inc, b)
fun main() {
//    println(sumInt(1, 10))
//    println(sumCube(1, 5))
//    println(piSum(25, 50))
    println(sumCubes(1.0, 10.0))
    println(sumCubes(1.0, 3.0))
    println(sumIntegers(1.0, 10.0))
//    println(8 * piSum(1, 1000))
//    println(integral( ::cube, 0.0, 1.0, 0.01))
//    println(integral( ::cube, 0.0, 1.0, 0.001))
//    println("Правило Симпсона (n=100): ${simpsonIntegral(::cube, 0.0, 1.0, 100)}")
//    println("Правило Симпсона (n=1000): ${simpsonIntegral(::cube, 0.0, 1.0, 1000)}")
//    println("Метод сумм (n=100): ${integral(::cube, 0.0, 1.0, 0.01)}")
//    println("Метод сумм (n=1000): ${integral(::cube, 0.0, 1.0, 0.001)}")
}
fun integral(f: (Double) -> Double, a: Double, b: Double, dx: Double): Double {
    fun addDX(x: Double) = x + dx
    return sum({ f(it) }, a + (dx / 2), { addDX(it) }, b) * dx
}
fun simpsonIntegral(f: (Double) -> Double, a: Double, b: Double, n: Int): Double {
    val h = (b - a) / n
    var sum = f(a) + f(b)

    for (k in 1 until n) {
        val coefficient = if (k % 2 == 0) 2 else 4
        sum += coefficient * f(a + k * h)
    }
    return sum * h / 3
}

fun piSum(a: Double, b: Double): Double {
    fun piTerm(x: Double): Double = 1.0 / (x * (x + 2))
    fun piNext(x: Double) = x + 4
    return sum(::piTerm, a, ::piNext, b)
    val piTerm: (Double) -> Double = { x: Double -> 1.0 / (x * (x + 2)) }
    val piNext: (Double) -> Double = { x: Double -> x + 4 }
    return sum(piTerm, a, piNext, b).toDouble()
}








