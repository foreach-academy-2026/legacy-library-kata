import { describe, expect, it } from 'vitest';
import { LibraryManager } from '../../src/LibraryManager.js';

// Étape 1 · Échauffement : les calculs de LibraryManager.
// Des fonctions simples : on leur donne des nombres, elles renvoient un résultat.
describe('LibraryManager · calculs', () => {
  const manager = new LibraryManager();

  it('additionne deux nombres', () => {
    // Arrange
    const a = 2;
    const b = 3;

    // Act
    const result = manager.add(a, b);

    // Assert
    expect(result).toBe(5);
  });

  it('soustrait deux nombres', () => {
    // Arrange
    const a = 5;
    const b = 3;

    // Act
    const result = manager.sub(a, b);

    // Assert
    expect(result).toBe(2);
  });

  it('multiplie deux nombres', () => {
    // Arrange
    const a = 4;
    const b = 6;

    // Act
    const result = manager.mul(a, b);

    // Assert
    expect(result).toBe(24);
  });

  it('divise deux nombres entiers, sans garder les décimales (7 / 2 = 3)', () => {
    // Arrange
    const a = 7;
    const b = 2;

    // Act
    const result = manager.div(a, b);

    // Assert
    expect(result).toBe(3);
  });

  it('refuse une division par zéro', () => {
    // Arrange
    const a = 5;
    const b = 0;

    // Act & Assert
    expect(() => manager.div(a, b)).toThrow(Error);
  });
});
