package main;

import entities.Employe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            int n=3;
            for(int i=0;i<=n;i++) {
                Scanner sc = new Scanner(System.in);
                Employe e = new Employe();
                System.out.println("Employe : "+ (1+i));
                System.out.println("Donner le nom : ");
                e.setNom(sc.nextLine()); //permet de saisir une chaine de caractere et d'aller la ligne d'apres

                System.out.println("Donner le prénom : ");
                e.setPrenom(sc.nextLine());

                System.out.println("Donner le fonction : ");
                e.setFonction(sc.nextLine());

                do{
                    System.out.println("Donner l'age : ");
                    e.setAge(sc.nextInt());
                }while(e.getAge() <= 0);
                sc.nextLine(); //fflush(stdin);

                do{
                    System.out.println("Donner le salaire : ");
                    e.setSalaire(sc.nextInt());
                }while(e.getSalaire() <= 0);

                System.out.println(e);

            }
        }
    }
