import { beforeEach, describe, expect, it } from 'vitest';
import { DatabaseHelper } from '../../src/DatabaseHelper.js';
import { LibraryManager } from '../../src/LibraryManager.js';
import { TestData } from '../TestData.js';

// Étape 4 · Le nombre maximum d'emprunts selon le type d'utilisateur.
describe("LibraryManager · limites d'emprunt", () => {
  const manager = new LibraryManager();

  beforeEach(() => {
    // La « base de données » est partagée par tous les tests (tableaux statiques) :
    // on la remet dans son état de départ avant chaque test.
    DatabaseHelper.reset();
  });

  it('un étudiant peut emprunter 3 livres', () => {
    // Arrange : Alice est étudiante ; on ajoute 3 livres à la bibliothèque
    TestData.addBook('111');
    TestData.addBook('222');
    TestData.addBook('333');

    // Act
    manager.createLoan('111', 'Alice');
    manager.createLoan('222', 'Alice');
    manager.createLoan('333', 'Alice');

    // Assert
    expect(manager.listLoansFor('Alice')).toHaveLength(3);
  });

  it('un étudiant ne peut pas emprunter un 4e livre', () => {
    // Arrange : Alice atteint d'abord son quota de 3 emprunts, puis un 4e livre est disponible
    for (let i = 1; i <= 3; i++) {
      TestData.addBook(`book-${i}`);
      manager.createLoan(`book-${i}`, 'Alice');
    }
    TestData.addBook('book-4');

    // Act & Assert
    expect(() => manager.createLoan('book-4', 'Alice')).toThrow(Error);
  });

  it('un enseignant peut emprunter 5 livres', () => {
    // Arrange : Bob est enseignant au démarrage ; on crée 5 livres disponibles
    for (let i = 1; i <= 5; i++) {
      TestData.addBook(`book-${i}`);
    }

    // Act
    for (let i = 1; i <= 5; i++) {
      manager.createLoan(`book-${i}`, 'Bob');
    }

    // Assert
    expect(manager.listLoansFor('Bob')).toHaveLength(5);
  });

  it('un enseignant ne peut pas emprunter un 6e livre', () => {
    // Arrange : Bob emprunte 5 livres (sa limite), un 6e livre existe
    for (let i = 1; i <= 5; i++) {
      TestData.addBook(`book-${i}`);
      manager.createLoan(`book-${i}`, 'Bob');
    }
    TestData.addBook('book-6');

    // Act & Assert
    expect(() => manager.createLoan('book-6', 'Bob')).toThrow(Error);
  });

  it("un invité ne peut emprunter qu'un seul livre", () => {
    // Arrange : aucun invité n'existe au démarrage, on en crée un qui emprunte déjà 1 livre
    TestData.addUser('Gaston', 'GUEST');
    TestData.addBook('111');
    TestData.addBook('222');
    manager.createLoan('111', 'Gaston');

    // Act & Assert : le 1er a réussi, le 2e doit être refusé
    expect(manager.listLoansFor('Gaston')).toHaveLength(1);
    expect(() => manager.createLoan('222', 'Gaston')).toThrow(Error);
  });

  it('un bibliothécaire ne peut pas emprunter un 11e livre', () => {
    // Arrange : aucun bibliothécaire n'existe au démarrage ; on en crée un et il emprunte 10 livres
    TestData.addUser('Claire', 'LIBRARIAN');
    for (let i = 1; i <= 10; i++) {
      TestData.addBook(`book-${i}`);
      manager.createLoan(`book-${i}`, 'Claire');
    }
    TestData.addBook('book-11');

    // Act & Assert
    expect(() => manager.createLoan('book-11', 'Claire')).toThrow(Error);
  });

  it('un emprunt refusé laisse le livre disponible', () => {
    // Arrange : Alice atteint sa limite de 3 emprunts, un 4e livre est libre
    for (let i = 1; i <= 3; i++) {
      TestData.addBook(`book-${i}`);
      manager.createLoan(`book-${i}`, 'Alice');
    }
    TestData.addBook('444');

    // Act
    expect(() => manager.createLoan('444', 'Alice')).toThrow(Error);

    // Assert : l'échec ne doit pas avoir modifié l'état du livre
    expect(manager.findBook('444')?.isBorrowed).toBe(false);
  });
});
