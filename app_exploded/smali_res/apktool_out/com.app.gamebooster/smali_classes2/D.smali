.class public final LD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC;


# instance fields
.field public final a:LtP;


# direct methods
.method public constructor <init>(LtP;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LD;->a:LtP;

    return-void
.end method


# virtual methods
.method public final F(I)J
    .locals 2

    invoke-virtual {p0, p1}, LD;->a(I)[B

    move-result-object p1

    const/4 v0, 0x0

    array-length v1, p1

    invoke-static {v0, p1, v1}, LIK1;->y0(I[BI)J

    move-result-wide v0

    return-wide v0
.end method

.method public final a(I)[B
    .locals 1

    iget-object v0, p0, LD;->a:LtP;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lgy1;->a(I)[B

    move-result-object p1

    return-object p1
.end method

.method public final nextLong()J
    .locals 3

    iget-object v0, p0, LD;->a:LtP;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0x8

    invoke-static {v0}, Lgy1;->a(I)[B

    move-result-object v0

    const/4 v1, 0x0

    array-length v2, v0

    invoke-static {v1, v0, v2}, LIK1;->y0(I[BI)J

    move-result-wide v0

    return-wide v0
.end method
