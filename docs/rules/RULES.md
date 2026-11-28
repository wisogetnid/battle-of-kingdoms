<!-- Generated from the game's default settings by RulesMarkdownTests. Don't edit by hand: change the rules in src/main/kotlin/org/battleofkingdoms/rules/Rules.kt, run the tests and `mise run accept`. -->

# Battle of Kingdoms: How to Play

3–5 players lead small tribes. Every turn you build up an army, then secretly decide how much of it to send into one big battle. Win a battle to earn a victory point (VP) or an artifact. **The first player to 3 VP wins.**

## A turn

Every turn has two phases. Everyone acts at the same time.

### 1. Build-up

You receive 1 Horde and draw 2 resources at random (Wood, Iron or Essence). Everyone gets the same, and you start the game with nothing else. Then do any of the following, as often as you can afford, and mark yourself ready:

- Trade any resource for 1 Horde.
- Upgrade to tier 1: Horde + Wood → Bow, Horde + Iron → Sword, Horde + Essence → Mage.
- Upgrade to tier 2: Bow + Wood → Warbow, Sword + Iron → Knight, Mage + Essence → High Mage.

A unit climbs only one tier per turn: a Bow you build this turn can become a Warbow next turn.

### 2. Battle

Everyone secretly commits any part of their creatures, or nothing. Then all armies are revealed, and every pair of players who committed something fights a duel.

- Duel strength: every creature attacks for 1, plus its single best bonus against that opponent's army (table below). Bonuses never add up.
- Score: add up your margins over all your duels. Winning one duel 5:2 and losing another 3:4 scores +3 − 1 = +2.
- Winner: the single highest score. If several players share it, the one who committed the most creatures wins. If that's shared too, or nobody committed anything, nobody wins and nobody scores. A player who commits alone wins without a fight.
- Sitting out: if you commit nothing, you fight no duels, score 0 and lose nothing.
- Casualties: everyone who fought loses half of what they committed, picked at random. The winner rounds down, everyone else rounds up (3 creatures: the winner loses 1, the others lose 2). Survivors go back to your hand.

## Bonuses

The lines counter each other in a triangle: Bow beats Mage, Sword beats Bow, Mage beats Sword.

| Attacker | vs Horde | vs the tier-1 unit it counters | vs any other tier-1 unit | vs the tier-2 unit it counters |
| --- | --- | --- | --- | --- |
| Horde | — | — | — | — |
| Tier 1 (Bow, Sword, Mage) | +1 | +1 | — | +1 |
| Tier 2 (Warbow, Knight, High Mage) | +4 | +4 | +2 | +2 |

Example: a Warbow facing an army with a Bow and a Horde takes its best bonus, +4, so it attacks for 5. Against an army of only Swords it gets +2 and attacks for 3. Any matchup not in the table gives nothing.

## The prize: a VP or an artifact

The battle's winner turns over the top card of the artifact stack. Only the winner sees it. They take either:

- the artifact: it's theirs for the rest of the game and everyone sees it, but they get no VP for this battle; or
- 1 VP: the artifact is shuffled back into the stack. Only the winner knows which one it was.

Once the stack is empty, a winner simply takes the VP. A game can also be played without artifacts; then every win is worth 1 VP.

| Artifact | Effect for its owner |
| --- | --- |
| Resilient Banner | Your casualties always round down, win or lose. |
| Horn of Frenzy | Every Horde in your army gets +1 in every duel. |
| Famous Crown | 1 extra Horde in your income after every battle you committed creatures to. |
| Transmuter Stone | Once per turn during build-up, swap one resource for a random one of the other two kinds. |

Artifacts start working from the turn after you take them.

## Tips

- Every Horde you commit gives each upgraded opponent its Horde bonus, but Horde are also your cheapest casualties.
- A tier-2 unit costs three cards over two turns and hits hard: against 3 Horde it attacks for 5, while a tier-1 unit plus a Horde attacks for 3.
- You see every army after each battle. Remember what each opponent likes to field.
- Sitting a battle out keeps your army safe for a bigger one later.
