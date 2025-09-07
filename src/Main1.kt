/*---------------------------MIT SICP TASKS----------------------------*/

///* Написать 2 функции factorial и aproximation (вычесляющее значение приблеженное к Pi)
//Product вместо сложения использует произведение (умножение) значений (мы не можем умножать на 0)
//factorial передает в параметры product it
//
//
//approximation вызывавет функцию wallisTerm с одним параметром и передает результат функции в product
//для product в качестве параметров a = 1
//*/
//fun main() {
//    // Тест факториала
////    println("5! = ${factorial(5)}")
//    println(sum(1, 5))
//    println(product(5))
//
//    // Приближение Pi
////    println("Pi ≈ ${piApproximation(1000)}")
//}
//fun sqrt(n: Int): Int {
//    if (n < 2) return n
//    var i = 1
//
//    while (i * i <= n) {
//        i++
//    }
//    return i - 1
//}
//fun isPrime(n: Int): Boolean {
//    if (n < 2) return false
//    for (i in 2..sqrt(n)) {
//        if (n % i == 0) return false
//    }
//    return true
//}
//fun accumulate(
//    combiner: (Double, Double) -> Double,
//    null_value: Double,
//    term: (Int) -> Double,
//    a: Int,
//    next: (Int) -> Int,
//    b: Int,
//    filter:(Int) -> Boolean
//): Double {
//    tailrec fun iter(current: Int, result: Double): Double {
//        if (current > b) {
//            return result
//        } else {
//            val newResult = if (filter(current)) {
//                combiner(term(current), result)
//            } else {
//                result
//            }
//            return iter(next(current), newResult)
//        }
//    }
//    return iter(a, null_value)
//}
//
//fun gcd(a: Int, b: Int): Int {
//    return if (b == 0) a else gcd(b, a % b)
//}
//
//fun sum(i: Int,
////    term:(Int) -> Double, a: Int, next:(Int) -> Int, b: Int
//n: Int): Double {
////    tailrec fun iter(a: Int, result: Double): Double {
////        return if(a > b) {
////            result
////        } else {
////            iter(next(a), result + term(a))
////        }
////    }
////    return iter(a, 1.0)
//    return accumulate(
//        {x, y -> x + y},
//        0.0,
//        {it.toDouble()},
//        i,
//        {it + 1},
//        n,
//        ::isPrime
//            )
//}
//
//// Процедура product - аналог sum, но для произведения
//fun product(n: Int
////    term:(Int) -> Double, a: Int, next:(Int) -> Int, b: Int
//): Double {
////    tailrec fun iter(a: Int, result: Double): Double {
////        return if(a > b) {
////            result
////        } else {
////            iter(next(a), result * term(a))
////        }
////    }
//    return accumulate(
//        {x, y -> x * y},
//        1.0,
//        {it.toDouble()},
//        1,
//        {it + 1},
//        n - 1,
//        { i -> gcd(i, n) == 1})
//}
//
//// Факториал через product
////fun factorial(n: Int): Double {
////    return product({it.toDouble()}, 1, {it + 1}, n)
////}
//
//
//// Приближение Pi по формуле Валлиса
//
////fun piApproximation(n: Int): Double {
////    fun wallisTerm(k: Int): Double {
////        val numerator = if (k % 2 != 0) (k + 1).toDouble() else k.toDouble()
////        val denominator = if (k % 2 != 0) k.toDouble() else (k + 1).toDouble()
////        return numerator / denominator
////    }
////    val resultProduct = product(::wallisTerm, 1, {it + 1}, n)
////    return resultProduct * 2.0
////}
fun square(x: Double): Double = x * x
//fun f(x: Int, y: Int): Int {
//    return ({ a: Int, b: Int ->
//        x * square(a) + (y * b) + (a * b)
//    })(1 + (x * y), 1 - y)
//
//}

//вызов let для функции котлин: сначала в скобочках (теле) создаем вырожение для передаваемых значений
//затем вызываем .let: (<выражение - функция, вычесление> to <выражение - функция, вычесление>).let{}
//после в теле лет определяем переданные выражения (выр1 to выр2).let{(пер1, пер2) ->}
//затем подставляем само выражение дял вычесления переменных  <пер n> имеет значение <выр n> в < -> теле>
// fun f1(x: Int, y: Int): Int = (1 + x * y to 1 - y).let { (a, b) ->
//     x * square(a) + y * b + a * b
//}
//fun f2(x: Int): Int = 3.let { x ->
//    x + x * 10
//} + x
//fun f3(x: Int): Int = (3 to x + 2).let { (x, y) ->
//    x * y
//}
fun f4(g: (Double) -> Double): Double {
    return g(2.0)
}
//
//fun main() {
//    println(f(2, 2))
//    println(f1(2, 2))
//    println(f2(5))
//    println(f3(2))
//    println(f4(::square))
//    val x = { z: Int -> z * (z + 1)}
//    println(f4(x))
//    println(f4({it}))
//}

//Раздел 1.3.3
fun average(neg_point: Double, pos_point: Double): Double {
    return (neg_point + pos_point) / 2
}
fun close_enough(x: Double, y: Double): Boolean {
    return abs(x - y) < 0.001
}
fun abs(x: Double): Double{
    if (x < 0) return -x
    return x
}
fun search(f:(Double) -> Double,
           neg_point: Double,
           pos_point: Double
): Double = average(neg_point, pos_point).let { midPoint ->
    if (close_enough(neg_point, pos_point)) {
        midPoint
    } else {
        f(midPoint).let { testValue ->
            if (testValue > 0) {
                search(f, neg_point, midPoint)
            } else if (testValue < 0) {
                search(f, midPoint, pos_point)
            } else {
                midPoint
            }
        }
    }
}
fun halfIntervalMeth(f:(Double) -> Double,
                     a: Double,
                     b: Double): Double = (f(a) to f(b)).let { (a_value, b_value) ->
    if (a_value < 0 && b_value > 0) {
        search(f, a, b)
    } else if (b_value < 0 && a_value > 0) {
        search(f, b, a)
    } else {
        error("У аргументов не разные знаки")
    }
}
fun tolerance(): Double {
    return 0.00001
}
fun fixed_point(f:(Double) -> Double, first_guess: Double): Double {
    var count = 0
    fun close_enough(v1: Double, v2: Double): Boolean {
        return abs(v1 - v2) < tolerance()
    }
    tailrec fun newTry(guess: Double): Double = (f(guess)).let { next ->
//       println(guess)
//       count++
        if (close_enough(guess, next)) {
            return@let next
        }
//       println(count)
        return@let newTry(next)
    }
    return newTry(first_guess)
}
//fun sqrt(x: Double): Double {
////    return fixed_point({y -> average(y, x / y)}, 1.0)
//    return fixed_point(averageDamp { y -> x / y }, 1.0)
//}
fun gf(): Double {
    return fixed_point({x -> 1 + (1 / x)}, 1.0)
}
fun `x^x`(): Double {
    return fixed_point({x -> Math.log(1000.0) / Math.log(x)}, 2.0)
}
//fun gf1(): Double {
//    return cont_trac({ 1.0 }, { 1.0 }, 20)
//}
//fun cont_trac(n: (Int) -> Double, d:(Int) -> Double, k: Double): Double {
//    fun iter(i: Int): Double {
//        if (i > k) return 0.0
//        val ni = n(i)
//        val di = d(i)
//        return if (i.toDouble() == k) {
//            ni / di
//        } else {
//            ni / (di + iter(i + 1))
//        }
//
//    }
//    return iter(1)
//}
fun cont_trac(n: (Int) -> Double, d:(Int) -> Double, k: Int): Double {
    fun iter(i: Int, acc: Double): Double {
        if (i < 1) return acc
        val nextAcc = n(i) / (d(i) + acc)
        return iter(i - 1, nextAcc)

    }
    return iter(k, 0.0)
}
fun d(i: Int): Double {
    return if ((i + 1) % 3 == 0 && i % 3 != 0) {
        val k = (i + 1) / 3
        2.0 * k
    } else {
        1.0
    }
}
fun gf1(k: Int): Double {
    val n: (Int) -> Double = {1.0}
    val d: (Int) -> Double = { i->
        if (i % 3 == 2) {
            2.0 * ((i + 1) / 3)
        } else {
            1.0
        }
    }
    return 2.0 + cont_trac(n, d, k)
}

//fun tan_cf(x: Double, k: Int): Double {
//    val n: (Int) -> Double = { i ->
//        if (i == 1) x
//        else -x * x
//    }
//    val d: (Int) -> Double = { i ->
//        2 * i - 1.0
//    }
//    return cont_trac(n, d, k)
//}

fun tan_cf(x: Double, k: Int): Double {
    val n: (Int) -> Double = { i ->
        if (i == 1) x
        else -x * x
    }
    val d: (Int) -> Double = { i ->
        2.0 * i - 1.0
    }
    return cont_trac(n, d, k)
}

fun averageDamp(f: (Double) -> Double): (Double) -> Double {
    return { x: Double -> average(x, f(x)) }
}

fun cubeRoot(x: Double): Double {
    return fixed_point(averageDamp { y -> x / square(y) }, 1.0)
}

//fun dx() = 0.00001
val dx = 0.00001

tailrec fun deriv(g: (Double) -> Double): (Double) -> Double {
    return {x -> (g(x + dx) - g(x)) / dx}
}

tailrec fun newtonTransform(g: (Double) -> Double): (Double) -> Double {
    return {x -> x - g(x) / (deriv( g )(x)) }
}

tailrec fun newtonsMet(g: (Double) -> Double, guess: Double): Double {
    return fixed_point(newtonTransform(g), guess)
}

fun sqrt(x: Double): Double {
//    return newtonsMet({y -> square(y) - x}, 1.0)
//    return fixPointOfTrans({y -> x / y}, ::averageDamp, 1.0)
    return fixPointOfTrans({y -> square(y) - x}, ::newtonTransform, 1.0)
}

fun fixPointOfTrans(g: (Double) -> Double,
                    transform: ((Double) -> Double) -> (Double) -> Double, guess: Double): Double {
    return fixed_point(transform(g), guess)
}

tailrec fun cubic(a: Double, b: Double, c: Double): (Double) -> Double {
    return { x -> cube(x) + a * square(x) + b * x + c }
}
fun inc(n: Double): Double {
    return n + 1
}
fun double1(f: (Double) -> Double): (Double) -> Double {
    return {x -> f(f(x)) }
}

fun compose(f: (Double) -> Double, g: (Double) -> Double): (Double) -> Double {
    return {x -> f(g(x))}
}

//fun repeated(f: Func, n: Int): Func {
////    return if (n == 0) {
////        x -> x
////    } else if (n == 1) {
////        f
////    } else {
////        compose(f, repeated(f, n - 1))
////    }
////    return if (n == 0) {
////        x -> x
////    } else {
////        {x -> repeated(f, n - 1)(f(x))}
////    }
//    return {x ->
//        var result = x
//        for (i in 1..n) {
//            result = f(result)
//        }
//        result
//    }
//}

//fun <T> repeated(f: (T) -> T, n: Int): (T) -> T {
//    return when {
//        n <= 0 -> { x -> x } // тождественная функция
//        n == 1 -> f
//        else -> { x -> repeated(f, n - 1)(f(x)) }
//        // или через compose, если определён для (T)->T
//    }
////    return if (n == 0) {
////            x -> x
////    } else if (n == 1) {
////        f
////    } else {
////        { x -> repeated(f, n - 1)(f(x)) }
////    }
//}

fun repeated(transform: (Func) -> Func, n: Int): (Func) -> Func =
    when {
        n <= 0 -> { x -> x }
        n == 1 -> transform
        else -> { f ->
            var result: Func = f
            repeat(n) {
                result = transform(result)
            }
            result
        }
    }
fun smooth(f: (Double) -> Double, dx: Double): (Double) -> Double {
    return {x -> (f(x - dx) + f(x) + f(x + dx)) / 3}
}
//typealias FT<T> = (T) -> T
typealias Func = (Double) -> Double
fun nSmooth(f: Func, dx: Double, n: Int): Func {
    return repeated({g: Func -> smooth(g, dx)}, n)(f)
}

fun log2Floor(n: Int): Double {
    tailrec fun iter(k: Int, count: Double): Double {
        if (k > 2) {
            return count
        } else {
            return iter((k / 2), count + 1)
        }
    }
    return iter(n, 0.0)
}

fun nSqrt(x: Double, n: Int): Double = log2Floor(n).let { k ->
    fixed_point(
        repeated(::averageDamp, k.toInt())({ y: Double ->
            x / Math.pow(y, (n - 1).toDouble())
        }),
        1.0
    )
}

fun main() {
//    println(search({ x -> x * x}, -3.toDouble(), 6.toDouble()))
//    println(search({ x -> x }, -3.toDouble(), 6.toDouble()))
//    println(halfIntervalMeth({ x -> x }, -3.toDouble(), 6.toDouble()))
////    println(halfIntervalMeth({ x -> x * x }, -3.toDouble(), 6.toDouble()))
//    println(halfIntervalMeth( Math::sin, 2.0, 4.0))
//    println(halfIntervalMeth({ x -> (x * x * x) - (2 * x) - 3 }, 1.0, 2.0))
//    println(fixed_point(Math::cos, 1.0))
//    println(fixed_point({y -> Math.cos(y) + Math.sin(y) }, 1.0))
//    println(sqrt(25.0))
//    println(gf())
//    println(`x^x`())
//    println(gf1())
//    for (k in 1..20) {
//        println(cont_trac({ 1.0 }, { 1.0 }, k))
//    }
//    val x = Math.PI / 4
//    for (k in 1..10) {
////        println(gf1(k))
//        println(tan_cf(x, k))
//    }
//    println(averageDamp(::square)(10.0))
//    println(sqrt(25.0))
//    println(cubeRoot(27.0))
//    println(deriv( ::cube)(5.0))
//    println(sqrt(25.0))
//    println(newtonsMet(cubic(0.0, -2.0, -5.0), 1.0))
//    println(  double1( ::inc )(1.0))
//    println( double1( double1(double1(::inc)))(5.0))
//    println( compose(::square, ::inc) (6.0))
//    println( repeated(::square, 2)(5.0))
//    println( smooth(::square, 1.0)(5.0))
//    println( nSmooth(::square, 1.0, 3)(5.0))

    println(nSqrt(16.0, 2))   // 4.0
    println(nSqrt(81.0, 4))   // 3.0
    println(nSqrt(256.0, 8))  // 2.0
    println(nSqrt(32.0, 5))   // 2.0

//    println(sqrt(50.0))
}

