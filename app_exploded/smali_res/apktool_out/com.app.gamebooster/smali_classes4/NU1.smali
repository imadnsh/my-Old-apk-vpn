.class public final LNU1;
.super LOQ;
.source "SourceFile"


# instance fields
.field public final c:Ldg2;


# direct methods
.method public constructor <init>(LKU1;Ldg2;)V
    .locals 1

    const-string v0, "attributes"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, LOQ;-><init>(LKU1;)V

    iput-object p2, p0, LNU1;->c:Ldg2;

    return-void
.end method


# virtual methods
.method public final D0(LKU1;)LNQ;
    .locals 2

    new-instance v0, LNU1;

    iget-object v1, p0, LNU1;->c:Ldg2;

    invoke-direct {v0, p1, v1}, LNU1;-><init>(LKU1;Ldg2;)V

    return-object v0
.end method

.method public final o0()Ldg2;
    .locals 1

    iget-object v0, p0, LNU1;->c:Ldg2;

    return-object v0
.end method
