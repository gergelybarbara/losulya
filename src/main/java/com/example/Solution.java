/*
* File: Solution.java
* Author: Gergely Barbara
* Copyright: 2026, Gergely Barbara
* Group: SZOFT II-E
* Date: 2026-02-22
* Github: https://github.com/gergelybarbara/
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Solution {
    public void startTask0375() {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Mellkas kerület (cm): ");
            String mellkasStr = sc.nextLine();
            double mellkas = Double.parseDouble(mellkasStr);

            System.out.println("Hossz (cm): ");
            String hosszStr = sc.nextLine();
            double hossz = Double.parseDouble(hosszStr);

            double loSulya = calcWeight(mellkas, hossz);

            System.out.printf("Ló súlya: %10.2f kg\n", loSulya);
        }
    }

    public double calcWeight(double mellkas, double hossz) {
        return (mellkas * mellkas * hossz) / 11877;
    }
}
