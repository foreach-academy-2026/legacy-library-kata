import { beforeEach, describe, expect, it } from 'vitest';
import { DatabaseHelper } from '../../src/DatabaseHelper.js';
import { LibraryManager } from '../../src/LibraryManager.js';
import { TestData } from '../TestData.js';

// Étape 2 · Rechercher un livre ou un utilisateur.
describe('LibraryManager · recherche', () => {
  const manager = new LibraryManager();

  beforeEach(() => {
    // La « base de données » est partagée par tous les tests (tableaux statiques) :
    // on la remet dans son état de départ avant chaque test.
    DatabaseHelper.reset();
  });

  it('trouve un livre grâce à son ISBN', () => {
    // Arrange : au démarrage, « Clean Code » (ISBN 123-456) est dans la bibliothèque

    // Act
    const book = manager.findBook('123-456');

    // Assert
    expect(book).not.toBeNull();
    expect(book?.title).toBe('Clean Code');
  });

  it('ne trouve aucun livre pour un ISBN inconnu', () => {
    // Arrange : aucun livre n'a l'ISBN 000-000

    // Act
    const book = manager.findBook('000-000');

    // Assert
    expect(book).toBeNull();
  });

  it('trouve un utilisateur grâce à son nom', () => {
    // Arrange : au démarrage, Alice (STUDENT) est inscrite

    // Act
    const user = manager.findUser('Alice');

    // Assert
    expect(user).not.toBeNull();
    expect(user?.name).toBe('Alice');
    expect(user?.type).toBe('STUDENT');
  });

  it('ne trouve aucun utilisateur pour un nom inconnu', () => {
    // Arrange : personne ne s'appelle Inconnu

    // Act
    const user = manager.findUser('Inconnu');

    // Assert
    expect(user).toBeNull();
  });

  it('trouve un livre ajouté par le test', () => {
    // Arrange
    const added = TestData.addBook('111');

    // Act
    const book = manager.findBook('111');

    // Assert
    expect(book).toBe(added);
  });
});
