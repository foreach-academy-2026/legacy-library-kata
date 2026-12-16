<?php

declare(strict_types=1);

namespace LegacyLibrary\Tests\Unit;

use LegacyLibrary\LibraryManager;
use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\Attributes\TestDox;
use PHPUnit\Framework\TestCase;

/**
 * Étape 1 · Échauffement : les calculs de LibraryManager.
 * Des fonctions simples : on leur donne des nombres, elles renvoient un résultat.
 */
final class CalculationTest extends TestCase
{
    private LibraryManager $manager;

    protected function setUp(): void
    {
        $this->manager = new LibraryManager();
    }

    #[Test]
    #[TestDox("additionne deux nombres")]
    public function addsTwoNumbers(): void
    {
        // Arrange
        $a = 2;
        $b = 3;

        // Act
        $result = $this->manager->add($a, $b);

        // Assert
        self::assertSame(5, $result);
    }

    #[Test]
    #[TestDox("soustrait deux nombres")]
    public function subtractsTwoNumbers(): void
    {
        // Arrange
        $a = 6;
        $b = 3;

        // Act
        $result = $this->manager->sub($a, $b);

        // Assert
        self::assertSame(3, $result);
    }

    #[Test]
    #[TestDox("multiplie deux nombres")]
    public function multipliesTwoNumbers(): void
    {
        $a = 4;
        $b = 5;

        $result = $this->manager->mul($a, $b);

        self::assertSame(20, $result);
    }

    #[Test]
    #[TestDox("divise deux nombres entiers, sans garder les décimales (7 / 2 = 3)")]
    public function dividesTwoNumbers(): void
    {
        $a = 7;
        $b = 2;

        $result = $this->manager->div($a, $b);

        self::assertSame(3, $result);
    }

    #[Test]
    #[TestDox("refuse une division par zéro")]
    public function rejectsADivisionByZero(): void
    {
        $this->expectException(\Throwable::class);

        $this->manager->div(10, 0);
    }
}
