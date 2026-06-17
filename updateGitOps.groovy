def call(tag) {

  sh """

  git clone https://github.com/<user>/gitops-repo.git

  cd gitops-repo

  sed -i '' \
  "s/tag:.*/tag: ${tag}/g" \
  values.yaml

  git add .

  git commit -m "update image"

  git push

  """

}