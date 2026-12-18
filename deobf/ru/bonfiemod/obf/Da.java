package ru.bonfiemod.obf;

public record Da(CZ license, byte[] payload, byte[] signature, String proof) {
}
