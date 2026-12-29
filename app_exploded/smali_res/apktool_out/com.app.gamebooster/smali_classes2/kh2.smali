.class public final Lkh2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lmh2;
.implements Ld02;


# instance fields
.field public final a:LCi;


# direct methods
.method public constructor <init>(LCi;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkh2;->a:LCi;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lkh2;->a:LCi;

    iget-boolean v0, v0, LCi;->e:Z

    return v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lkh2;->a:LCi;

    invoke-virtual {v0}, LCi;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
