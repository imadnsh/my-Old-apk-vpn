.class public abstract LKc0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVO1;


# instance fields
.field public final a:LVO1;


# direct methods
.method public constructor <init>(LVO1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKc0;->a:LVO1;

    return-void
.end method


# virtual methods
.method public d(J)LUO1;
    .locals 1

    iget-object v0, p0, LKc0;->a:LVO1;

    invoke-interface {v0, p1, p2}, LVO1;->d(J)LUO1;

    move-result-object p1

    return-object p1
.end method

.method public final g()Z
    .locals 1

    iget-object v0, p0, LKc0;->a:LVO1;

    invoke-interface {v0}, LVO1;->g()Z

    move-result v0

    return v0
.end method

.method public k()J
    .locals 2

    iget-object v0, p0, LKc0;->a:LVO1;

    invoke-interface {v0}, LVO1;->k()J

    move-result-wide v0

    return-wide v0
.end method
