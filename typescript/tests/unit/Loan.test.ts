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
    // Arrange : « Clean Code » (123-456) est disponible au démarrage

    // Act
    manager.createLoan('123-456', 'Alice');

    // Assert
    expect(manager.findBook('123-456')?.isBorrowed).toBe(true);
  });

  it("l'emprunt apparaît dans la liste des emprunts de l'utilisateur", () => {
    // Arrange : Alice n'a aucun emprunt au démarrage

    // Act
    manager.createLoan('123-456', 'Alice');

    // Assert
    const loans = manager.listLoansFor('Alice');
    expect(loans).toHaveLength(1);
    expect(loans?.[0].book.isbn).toBe('123-456');
  });

  it('la date de retour est dans 14 jours', () => {
    // Arrange : « Clean Code » (123-456) est disponible au démarrage

    // Act
    const loan = manager.createLoan('123-456', 'Alice');

    // Assert
    expect(loan).not.toBeNull();
    expect(TestData.daysBetween(loan!.loanDate, loan!.dueDate)).toBe(14);
  });

  it("refuse d'emprunter un livre inconnu", () => {
    // Arrange : aucun livre n'a l'ISBN 000-000

    // Act
    const loan = manager.createLoan('000-000', 'Alice');

    // Assert
    expect(loan).toBeNull();
  });

  it('refuse un emprunt pour un utilisateur inconnu', () => {
    // Arrange : personne ne s'appelle Inconnu

    // Act
    const loan = manager.createLoan('123-456', 'Inconnu');

    // Assert
    expect(loan).toBeNull();
    expect(manager.findBook('123-456')?.isBorrowed).toBe(false);
  });

  it("refuse d'emprunter un livre déjà emprunté", () => {
    // Arrange : Alice a déjà emprunté « Clean Code »
    manager.createLoan('123-456', 'Alice');

    // Act
    const loan = manager.createLoan('123-456', 'Bob');

    // Assert
    expect(loan).toBeNull();
    expect(manager.listLoansFor('Bob')).toHaveLength(0);
  });

  it('refuse de prêter un livre numérique', () => {
    // Arrange : « Effective Java » (999-888) est un livre numérique

    // Act & Assert
    expect(() => manager.createLoan('999-888', 'Alice')).toThrow();
  });
});
