.class public final LCZ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzZ;


# instance fields
.field public a:Lfh0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ldh0;->a:Ldh0;

    iput-object v0, p0, LCZ;->a:Lfh0;

    return-void
.end method


# virtual methods
.method public final a(Lfh0;)V
    .locals 0

    iput-object p1, p0, LCZ;->a:Lfh0;

    return-void
.end method

.method public final b()Lfh0;
    .locals 1

    iget-object v0, p0, LCZ;->a:Lfh0;

    return-object v0
.end method

.method public final copy()LzZ;
    .locals 2

    new-instance v0, LCZ;

    invoke-direct {v0}, LCZ;-><init>()V

    iget-object v1, p0, LCZ;->a:Lfh0;

    iput-object v1, v0, LCZ;->a:Lfh0;

    return-object v0
.end method
