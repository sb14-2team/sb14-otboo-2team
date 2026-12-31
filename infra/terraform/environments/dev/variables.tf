# 입력 변수

#
variable "vpc_cidr" {
  description = "VPC IPv4 CIDR block"
  type        = string
  default     = "10.0.0.0/16"
}

variable "availability_zones" {
  description = "Availability zones and subnet CIDR blocks"
  type = map(object({
    public_cidr      = string
    private_app_cidr = string
    private_db_cidr  = string
  }))

  default = {
    ap-northeast-2a = {
      public_cidr      = "10.0.1.0/24"
      private_app_cidr = "10.0.11.0/24"
      private_db_cidr  = "10.0.21.0/24"
    }
  }
}

variable "enable_nat_gateway" {
  description = "Enable NAT Gateway for private application subnets"
  type        = bool
  default     = false
}


