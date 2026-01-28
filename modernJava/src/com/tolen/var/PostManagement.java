package com.tolen.var;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PostManagement {
    public static void main(String[] args) {
        // Sin var
        List <Post> posts = List.of(
            new Post("tolen377", "Que tripas"),
            new Post("tolen377", "Como estan?"),
            new Post("luisNl", "Soy ganso")
        );

        Map<String, List<Post>> mapResult = posts.stream()
                .collect(Collectors.groupingBy(Post::getUsername));

        System.out.println(mapResult.getClass());
        System.out.println(mapResult);
        System.out.println("-------------->");

        // Con var
        // El tipo se infiere a partir de la instruccion que se esta ejecutando
        var varPosts = List.of(
            new Post("tolen377", "Que tripas"),
            new Post("tolen377", "Como estan?"),
            new Post("luisNl", "Soy ganso")
        );

        var varMapResult = posts.stream()
                .collect(Collectors.groupingBy(Post::getUsername));

        System.out.println(varMapResult.getClass());
        System.out.println(varMapResult);

    }

}
