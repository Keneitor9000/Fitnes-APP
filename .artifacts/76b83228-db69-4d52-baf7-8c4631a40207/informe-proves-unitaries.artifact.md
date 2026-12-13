# Informe de Proves Unitàries - FitnessApp

## 1. Activitat 1. Anàlisi de les proves existents

| Mètode existent | Entrades | Resultat esperat | Tipus de cas | Passa/falla |
| --- | --- | --- | --- | --- |
| `testCalcularIMC_ValorsStandard` | 70.0 kg, 175 cm | 22.86 | Normal | Passa |
| `testCalcularIMC_AlçadaBaixa` | 50.0 kg, 150 cm | 22.22 | Límit / Normal | Passa |
| `testCalcularIMC_AlçadaAlta` | 90.0 kg, 190 cm | 24.93 | Límit / Normal | Passa |
| `testCalcularIMC_PesVariat` | 55.0 kg, 160 cm | 21.48 | Normal | Passa |
| `testCalcularIMC_PesZero` | 0.0 kg, 170 cm | 0.0 | Invàlid / Límit | Passa |
| `testCalcularIMC_AlçadaZeroOInvalida` | 70.0 kg, 0 cm / -10 cm | 0.0 | Invàlid | Passa |
| `testCalcularIMC_PesNegatiu` | -5.0 kg, 170 cm | 0.0 | Invàlid | Passa |

### Preguntes:
1. **Per què hi ha set mètodes però més de set combinacions d’entrada?**
   Perquè alguns mètodes (com `testCalcularIMC_AlçadaZeroOInvalida`) comproven múltiples casos dins del mateix mètode de prova (alçada 0 i alçada negativa).
2. **Quina funció té el tercer paràmetre d’`assertEquals`?**
   Defineix la tolerància (delta) permeses en comparar nombres de tipus `Double` o `Float`, evitant errors d'arrodoniment de punt flotant.
3. **Per què no cal un emulador?**
   Perquè les proves unitàries s'executen localment a la JVM de la màquina host (unit tests), sense interactuar amb components d'Android UI ni dependre del dispositiu o emulador.

---

## 2. Activitat 2. Ampliació de proves (Casos autònoms)

| ID | Pes (kg) | Alçada (cm) | Objectiu | Resultat esperat |
| --- | --- | --- | --- | --- |
| U01 | 72.5 | 175 | Pes decimal | 23.67 |
| U02 | 65.0 | 173 | Arrodoniment | 21.72 |
| U03 | 1.0 | 1 | Límit positiu matemàtic | 10000.0 |
| U04 | 0.0 | 0 | Dues entrades nul·les en valor | 0.0 |
| U05 | -0.01 | 180 | Pes negatiu pròxim a zero | 0.0 |

---

## 3. Activitat 3. Detecció d'una regressió

| Mètode | Esperat | Obtingut amb el defecte | Resultat després de restaurar |
| --- | --- | --- | --- |
| `testCalcularIMC_ValorsStandard` | 22.86 | 23.0 | Passa (correcte) |
| `testCalcularIMC_AlçadaBaixa` | 22.22 | 22.0 | Passa (correcte) |

**Explicació:** Algunes proves poden continuar passant si el resultat arrodonit a l'enter coincideix casualment o si el test no comprova decimals estrictes (per exemple, si el valor sense decimals s'apropa). Al restaurar la funció original amb `round(imc * 100) / 100`, totes les proves tornen a passar amb precisió decimal completa.

---

## 4. Activitat 4. Nou requisit: valors no finits

- **Red:** Creació de proves per a `Double.NaN` i `Double.POSITIVE_INFINITY` que inicialment fallaven o retornaven NaN/Infinity.
- **Green:** Actualització de la validació a `if (alçada <= 0 || pes < 0 || !pes.isFinite()) return 0.0`.
- **Refactor:** Codi net i concís.
- **Per què `pes < 0` no és suficient?** Perquè `Double.NaN` i `Double.POSITIVE_INFINITY` no són estrictament menors que 0, però tampoc són nombres finits vàlids per calcular un IMC.

---

## 5. Resultat Final
- **Nombre total de proves executades:** 15 mètodes de prova.
- **Proves correctes:** 15.
- **Proves fallides:** 0.
- **Limitació de les proves:** Les proves comproven la lògica matemàtica pura de la funció, però no validen si els valors d'entrada provenen d'interaccions d'usuari reals a la interfície.
