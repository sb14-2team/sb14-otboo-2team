# State 저장

terraform {
  backend "s3" {
    bucket       = "otboo-tfstate-e8bd6dc60d0b7ac4dc3b71aa9f"
    key          = "dev/terraform.tfstate"
    region       = "ap-northeast-2"
    encrypt      = true
    use_lockfile = true
  }
}
