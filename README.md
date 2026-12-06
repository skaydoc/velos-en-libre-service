# Vélos en libre-service

Simulation en console d’un réseau de stations. Les usagers empruntent et rendent des vélos classiques ou électriques. Le centre de contrôle suit la disponibilité du parc, la maintenance et la redistribution entre stations. Le scénario de départ est défini dans `src/Main.java`.

**Auteurs du projet** — Aymane Harriga et Aghiles Dehbi.

## Compiler et lancer

Avec un JDK 17 ou ultérieur et GNU Make, exécuter `make run` depuis ce dossier. Le programme affiche les événements de la simulation. Une alternative PowerShell utilise directement le JDK.

```powershell
$sources = (Get-ChildItem src -Recurse -Filter *.java).FullName
javac -encoding UTF-8 -d out $sources
java -cp out Main
```

## Tests et archive

Pour utiliser `make test`, placer JUnit Platform Console Standalone 1.9.3 dans `lib/junit-platform-console-standalone-1.9.3.jar`. Les tests couvrent les vélos, les stations, les usagers et le centre de contrôle. `make jar` produit `out/bike-sharing.jar`, exécutable avec `java -jar out/bike-sharing.jar`.

## Organisation

- `src/model/` décrit le parc, les stations, les usagers et les accessoires.
- `src/service/` contient les interventions et les stratégies de redistribution aléatoire ou circulaire.
- `src/simulation/` orchestre les événements. Les situations d’échec métier sont définies dans `src/exception/`.
- `test/` contient les suites JUnit.

## Licence

La licence MIT couvre les contributions dont Aymane Harriga détient les droits. Les contributions des coauteurs, les supports de cours, les dépendances et les médias conservent leurs propres conditions. Avant redistribution, confirmer les droits des éléments tiers dont la licence reste indéterminée. [Texte de la licence MIT](LICENSE).
