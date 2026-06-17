def call(tag) {

  sh """

  git clone https://github.com/GokulGk01/gitops-repo.git

  cd gitops-repo

  sed -i '' \
  "s/tag:.*/tag: ${tag}/g" \
  values.yaml

  git add .

  git commit -m "update image"

  git push

  """

}