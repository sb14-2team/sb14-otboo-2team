
resource "aws_subnet" "public" {
  for_each = var.availability_zones

  vpc_id            = aws_vpc.main.id
  availability_zone = each.key
  cidr_block        = each.value.public_cidr

  map_public_ip_on_launch = false

  tags = {
    Name = "otboo-dev-public-${each.key}"
  }
}

resource "aws_subnet" "private_app" {
  for_each = var.availability_zones

  vpc_id            = aws_vpc.main.id
  availability_zone = each.key
  cidr_block        = each.value.private_app_cidr

  tags = {
    Name = "otboo-dev-private-app-${each.key}"
  }
}

resource "aws_subnet" "private_db" {
  for_each = var.availability_zones

  vpc_id            = aws_vpc.main.id
  availability_zone = each.key
  cidr_block        = each.value.private_db_cidr

  tags = {
    Name = "otboo-dev-private-db-${each.key}"
  }
}
