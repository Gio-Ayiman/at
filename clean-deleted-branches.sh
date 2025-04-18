#!/bin/bash

# Liste des branches à NE PAS supprimer
protected=("main" "master" "dev" "develop")

# Récupération des dernières infos du remote
git fetch -p

# Liste des branches locales
for branch in $(git for-each-ref --format='%(refname:short)' refs/heads/); do
  # Vérifie si la branche est protégée
  if [[ " ${protected[*]} " == *" $branch "* ]]; then
    echo "🚫 Branche protégée, non supprimée : $branch"
    continue
  fi

  # Vérifie si la branche existe encore sur le remote
  if ! git show-ref --verify --quiet refs/remotes/origin/$branch; then
    echo "🗑️ Suppression de la branche locale : $branch"
    git branch -d $branch || git branch -D $branch
  fi
done
