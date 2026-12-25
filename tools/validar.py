#!/usr/bin/env python3
"""Confere JSONs e referências de recursos do mod. Não substitui compilar e testar no jogo."""
import json, pathlib, sys

R = pathlib.Path(__file__).resolve().parent.parent / "src/main/resources"
A = R / "assets/brasilcraft"
erros, dados = [], {}
for f in R.rglob("*.json"):
    try:
        dados[f] = json.loads(f.read_text(encoding="utf-8"))
    except ValueError as e:
        erros.append(f"{f}: JSON inválido ({e})")

def textos(o):
    if isinstance(o, dict):
        for v in o.values():
            yield from textos(v)
    elif isinstance(o, list):
        for v in o:
            yield from textos(v)
    elif isinstance(o, str):
        yield o

for f, o in dados.items():
    if A not in f.parents or f.parent.name == "lang":
        continue
    for t in textos(o):
        if not t.startswith("brasilcraft:"):
            continue
        nome = t.split(":", 1)[1]
        alvo = A / (f"textures/{nome}.png" if "models" in f.parts else f"models/{nome}.json")
        if not alvo.exists():
            erros.append(f"{f.name}: falta {alvo.relative_to(A)}")

pt = dados.get(A / "lang/pt_br.json", {})
en = dados.get(A / "lang/en_us.json", {})
for chave in set(pt) ^ set(en):
    erros.append(f"tradução presente em um só idioma: {chave}")
for f in (A / "items").glob("*.json"):
    if not any(k.endswith(".brasilcraft." + f.stem) for k in pt):
        erros.append(f"item sem tradução: {f.stem}")

print("\n".join(erros) or f"OK: {len(dados)} arquivos JSON e suas referências conferidos")
sys.exit(bool(erros))
