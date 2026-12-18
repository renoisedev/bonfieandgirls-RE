package ru.bonfiemod.obf;

import java.util.List;

public record fs(List<fr> rows, int total, int page, int pages, boolean moderator) {
}
