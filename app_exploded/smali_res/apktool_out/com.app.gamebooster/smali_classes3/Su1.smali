.class public final LSu1;
.super LG;
.source "SourceFile"


# instance fields
.field public final e:LRc0;


# direct methods
.method public constructor <init>(LRc0;Lq41;LQU1;LIX1;)V
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2, p3, p4}, LG;-><init>(Lq41;LQU1;LIX1;)V

    iput-object p1, p0, LSu1;->e:LRc0;

    return-void
.end method


# virtual methods
.method public final j()LRc0;
    .locals 1

    iget-object v0, p0, LSu1;->e:LRc0;

    return-object v0
.end method
