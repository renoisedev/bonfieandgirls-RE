package ru.bonfiemod.obf;

import java.util.List;

public record fr(
   String id,
   String name,
   String author,
   boolean own,
   float length,
   boolean loop,
   boolean camera,
   List<String> cast,
   long updated,
   int downloads,
   String modVersion
) {
}
