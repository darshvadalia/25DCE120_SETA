package club.app;

import java.util.*;
import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
        } catch (Exception e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        for (Membership m : members) {

            if (m instanceof Freezable) {

                Freezable f = (Freezable) m;

                int days = 0;

                if (m.getName().equals("Meera")) {
                    days = 20;
                } else if (m.getName().equals("Karan")) {
                    days = 30;
                }

                if (m.getName().equals("Meera")) {
                    try {
                        f.freeze(20);
                        System.out.println(m.getName()
                                + ": frozen " + f.getFrozenDays()
                                + " day(s)");

                        f.freeze(15);

                    } catch (FreezeLimitException e) {
                        System.out.println(m.getName()
                                + ": " + e.getMessage());
                    }

                } else {
                    try {
                        f.freeze(days);
                        System.out.println(m.getName()
                                + ": frozen " + f.getFrozenDays()
                                + " day(s)");

                    } catch (FreezeLimitException e) {
                        System.out.println(m.getName()
                                + ": " + e.getMessage());
                    }
                }

            } else {
                System.out.println(m.getName()
                        + ": freezing not available for " + m.type());
            }
        }

        double total = 0;

        for (Membership m : members) {
            total += m.totalFee();
        }

        System.out.println("Memberships created: "
                + Membership.getCreated());

        System.out.println("Total fees: Rs. "
                + String.format("%.2f", total));
    }
}
