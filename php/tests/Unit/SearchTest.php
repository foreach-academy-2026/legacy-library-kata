<?php

declare(strict_types=1);

namespace LegacyLibrary\Tests\Unit;

use LegacyLibrary\DatabaseHelper;
use LegacyLibrary\LibraryManager;
use LegacyLibrary\Tests\TestData;
use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\Attributes\TestDox;
use PHPUnit\Framework\TestCase;

/**
 * Étape 2 · Rechercher un livre ou un utilisateur.
 */
final class SearchTest extends TestCase
{
    private LibraryManager $manager;

    protected function setUp(): void
    {
        // La « base de données » est partagée par tous les tests (tableaux statiques) :
        // on la remet dans son état de départ avant chaque test.
        DatabaseHelper::reset();
        $this->manager = new LibraryManager();
    }

    #[Test]
    #[TestDox("trouve un livre grâce à son ISBN")]
    public function findsABookByIsbn(): void
    {
        // Arrange : au démarrage, « Clean Code » (ISBN 123-456) est dans la bibliothèque

        // Act
        $book = $this->manager->findBook('123-456');

        // Assert
        self::assertNotNull($book);
        self::assertSame('Clean Code', $book->title);
    }

    #[Test]
    #[TestDox("ne trouve aucun livre pour un ISBN inconnu")]
    public function findsNoBookForAnUnknownIsbn(): void
    {
        // Act
        $book = $this->manager->findBook('999-999');

        // Assert
        self::assertNull($book);
    }

    #[Test]
    #[TestDox("trouve un utilisateur grâce à son nom")]
    public function findsAUserByName(): void
    {
        // Act
        $user = $this->manager->findUser('Alice');

        // Assert
        self::assertNotNull($user);
        self::assertSame('Alice', $user->name);
    }

    #[Test]
    #[TestDox("ne trouve aucun utilisateur pour un nom inconnu")]
    public function findsNoUserForAnUnknownName(): void
    {
        // Act
        $user = $this->manager->findUser('Zelda');

        // Assert
        self::assertNull($user);
    }

    #[Test]
    #[TestDox("trouve un livre ajouté par le test")]
    public function findsABookAddedByTheTest(): void
    {
        // Arrange : on ajoute un livre à la bibliothèque
        $added = TestData::addBook('987-654');

        // Act
        $book = $this->manager->findBook('987-654');

        // Assert
        self::assertNotNull($book);
        self::assertSame($added, $book);
    }
}
