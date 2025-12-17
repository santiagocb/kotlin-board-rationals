package rationals

import java.math.BigInteger

class Rational(n: BigInteger, d: BigInteger) : Comparable<Rational>  {
    private val n: BigInteger
    private val d: BigInteger

    init {
        require(d != BigInteger.ZERO) { "Denominator cannot be zero" }

        // Ensure the denominator is positive
        if (d < BigInteger.ZERO) {
            this.n = -n
            this.d = -d
        } else {
            this.n = n
            this.d = d
        }
    }

    // Add a normalized property
    val normalized: Rational
        get() {
            val gcd = n.gcd(d)
            return Rational(n / gcd, d / gcd)
        }


    infix operator fun plus(rational: Rational): Rational {
        return Rational((n * rational.d) + (rational.n * d), d * rational.d)
    }

    infix operator fun minus(rational: Rational): Rational {
        return Rational((n * rational.d) - (rational.n * d), d * rational.d)
    }

    infix operator fun times(rational: Rational): Rational {
        return Rational(n * rational.n, d * rational.d)
    }

    infix operator fun div(rational: Rational): Rational {
        return Rational(n * rational.d, d * rational.n)
    }

    operator fun unaryMinus(): Rational {
        return Rational(-n, d)
    }

    override fun compareTo(other: Rational): Int {
        val thisCrossProduct = n * other.d
        val otherCrossProduct = other.n * d

        return thisCrossProduct.compareTo(otherCrossProduct)
    }

    override fun toString(): String {
        val normalizedFormat = normalized
        return if (normalizedFormat.d == BigInteger.ONE) "${normalizedFormat.n}"
        else "${normalizedFormat.n}/${normalizedFormat.d}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Rational) return false

        val thisNormalized = this.normalized
        val otherNormalized = other.normalized
        return thisNormalized.n == otherNormalized.n && thisNormalized.d == otherNormalized.d
    }

    override fun hashCode(): Int {
        val normalized = normalized
        return 31 * normalized.n.hashCode() + normalized.d.hashCode()
    }
}

// infix extension function of Int, to create a Rational
infix fun Int.divBy(denominator: Int): Rational {
    val numerator = BigInteger.valueOf(this.toLong())
    val bigDenominator = BigInteger.valueOf(denominator.toLong())

    return Rational(numerator, bigDenominator)
}

infix fun Long.divBy(denominator: Long): Rational {
    val numerator = BigInteger.valueOf(this)
    val bigDenominator = BigInteger.valueOf(denominator)

    return Rational(numerator, bigDenominator)
}

infix fun BigInteger.divBy(denominator: BigInteger): Rational {
    return Rational(this, denominator)
}

fun String.toRational(): Rational {
    val list = split("/")
    return when (list.size) {
        1 -> BigInteger(list[0]) divBy BigInteger.ONE
        2 -> BigInteger(list[0]) divBy BigInteger(list[1])
        else -> throw IllegalArgumentException("No args valid to create a rational from this String")
    }
}


fun main() {
    val half = 1 divBy 2
    val third = 1 divBy 3

    val sum: Rational = half + third
    println(5 divBy 6 == sum)

    val difference: Rational = half - third
    println(1 divBy 6 == difference)

    val product: Rational = half * third
    println(1 divBy 6 == product)

    val quotient: Rational = half / third
    println(3 divBy 2 == quotient)

    val negation: Rational = -half
    println(-1 divBy 2 == negation)

    println((2 divBy 1).toString() == "2")
    println((-2 divBy 4).toString() == "-1/2")
    println("117/1098".toRational().toString() == "13/122")

    val twoThirds = 2 divBy 3
    println(half < twoThirds)

    println(half in third..twoThirds)

    println(2000000000L divBy 4000000000L == 1 divBy 2)

    println("912016490186296920119201192141970416029".toBigInteger() divBy
            "1824032980372593840238402384283940832058".toBigInteger() == 1 divBy 2)
}