import { beforeEach, describe, expect, it } from 'vitest';
import { DatabaseHelper } from '../../src/DatabaseHelper.js';
import { LibraryManager } from '../../src/LibraryManager.js';
import { TestData } from '../TestData.js';

// Étape 3 · Emprunter un livre avec createLoan.
describe('LibraryManager · emprunter un livre', () => {
  const manager = new LibraryManager();

  beforeEach(() => {
    // La « base de données » est partagée par tous les tests (tableaux statiques) :
    // on la remet dans son état de départ avant chaque test.
    DatabaseHelper.reset();
  });

  it('un étudiant emprunte un livre disponible', () => {
    // Arrange : au démarrage, Alice est étudiante et « Clean Code » (123-456) est disponible

    // Act
    const loan = manager.createLoan('123-456', 'Alice');

    // Assert
    expect(loan).not.toBeNull();
    expect(loan?.book.isbn).toBe('123-456');
    expect(loan?.user.name).toBe('Alice');
  });

  it("le livre emprunté n'est plus disponible", () => {
    // Arrange

    // Act
    manager.createLoan('123-456', 'Alice');

    // Assert
    const book = manager.findBook('123-456');
    expect(book?.isBorrowed).toBe(true);
  });

  it("l'emprunt apparaît dans la liste des emprunts de l'utilisateur", () => {
    // Arrange

    // Act
    manager.createLoan('123-456', 'Alice');
    const loans = manager.listLoansFor('Alice');

    // Assert
    expect(loans).toHaveLength(1);
    expect(loans?.[0].book.isbn).toBe('123-456');
  });

  it('la date de retour est dans 14 jours', () => {
    // Arrange

    // Act
    const loan = manager.createLoan('123-456', 'Alice');

    // Assert
    expect(loan).not.toBeNull();
    expect(TestData.daysBetween(loan!.loanDate, loan!.dueDate)).toBe(14);
  });

  it("refuse d'emprunter un livre inconnu", () => {
    // Arrange

    // Act
    const loan = manager.createLoan('isbn-inconnu', 'Alice');

    // Assert
    expect(loan).toBeNull();
  });

  it('refuse un emprunt pour un utilisateur inconnu', () => {
    // Arrange

    // Act
    const loan = manager.createLoan('123-456', 'Inconnu');

    // Assert
    expect(loan).toBeNull();
  });

  it("refuse d'emprunter un livre déjà emprunté", () => {
    // Arrange : Alice emprunte d'abord Clean Code
    manager.createLoan('123-456', 'Alice');

    // Act : Bob essaie d'emprunter le même livre
    const loan = manager.createLoan('123-456', 'Bob');

    // Assert
    expect(loan).toBeNull();
  });

  it('refuse de prêter un livre numérique', () => {
    // Arrange : Effective Java (999-888) est un livre numérique (EBook) présent au démarrage

    // Act & Assert : doit lever une erreur
    expect(() => manager.createLoan('999-888', 'Alice')).toThrow(Error);
  });
});
