package ru.gershaveut.egj.legacy;

public class Class {

    public static void classSET(byte classSET) {
        switch (classSET) {
            default:
                classSET = 1;
            case (1):
                Specifications.specificationsSET(8,5,6,4,3,4);
                Equipment.equipmentSET(1,1,1,1,1,1);
                Battle.spell[0] = true;
                Battle.hit[0] = true;
                Battle.hit[1] = true;
                break;
            case (2):
                Specifications.specificationsSET(7,6,3,4,5,5);
                Equipment.equipmentSET(2,2,2,2,0,2);
                Battle.spell[0] = true;
                Battle.spell[1] = true;
                Battle.hit[0] = true;
                break;
            case (3):
                Specifications.specificationsSET(7,7,7,7,7,7);
                Equipment.equipmentSET(0,0,0,0,0,0);
                Battle.hit[0] = true;
                Battle.hit[2] = true;
                break;
        }
    }
}
