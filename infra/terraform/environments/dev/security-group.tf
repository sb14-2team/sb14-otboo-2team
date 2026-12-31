locals {
  security_groups = {
    nginx    = "Security group for nginx"
    app      = "Security group for application servers"
    postgres = "Security group for PostgreSQL"
    redis    = "Security group for Redis"
  }

  internal_rules = {
    nginx_to_app = {
      source      = "nginx"
      destination = "app"
      port        = 8080
    }


    app_to_postgres = {
      source      = "app"
      destination = "postgres"
      port        = 5432
    }

    app_to_redis = {
      source      = "app"
      destination = "redis"
      port        = 6379
    }
  }
}

resource "aws_security_group" "this" {
  for_each = local.security_groups

  name        = "otboo-dev-${each.key}-sg"
  description = each.value
  vpc_id      = aws_vpc.main.id

  tags = {
    Name = "otboo-dev-${each.key}-sg"
  }
}


resource "aws_vpc_security_group_ingress_rule" "nginx_http" {
  security_group_id = aws_security_group.this["nginx"].id
  description       = "Allow HTTP for internet"

  cidr_ipv4   = "0.0.0.0/0"
  ip_protocol = "tcp"
  from_port   = 80
  to_port     = 80
}

resource "aws_vpc_security_group_ingress_rule" "internal" {
  for_each = local.internal_rules

  security_group_id = aws_security_group.this[each.value.destination].id

  referenced_security_group_id = aws_security_group.this[each.value.source].id

  ip_protocol = "tcp"
  from_port   = each.value.port
  to_port     = each.value.port

  description = each.key
}

resource "aws_vpc_security_group_egress_rule" "internal" {
  for_each = local.internal_rules

  security_group_id = aws_security_group.this[each.value.source].id

  referenced_security_group_id = aws_security_group.this[each.value.destination].id

  ip_protocol = "tcp"
  from_port   = each.value.port
  to_port     = each.value.port

  description = each.key
}

resource "aws_vpc_security_group_egress_rule" "https" {
  for_each = toset(["nginx", "app"])

  security_group_id = aws_security_group.this[each.key].id

  cidr_ipv4   = "0.0.0.0/0"
  ip_protocol = "tcp"
  from_port   = 443
  to_port     = 443

  description = "Allow outbound HTTPS"
}
