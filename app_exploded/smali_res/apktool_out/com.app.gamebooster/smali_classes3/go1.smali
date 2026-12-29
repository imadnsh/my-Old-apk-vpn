.class public final Lgo1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKj1;


# instance fields
.field public a:LoX0;

.field public final b:LYT0;


# direct methods
.method public constructor <init>(LoX0;LYT0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgo1;->a:LoX0;

    iput-object p2, p0, Lgo1;->b:LYT0;

    return-void
.end method


# virtual methods
.method public final Q()Z
    .locals 1

    iget-object v0, p0, Lgo1;->b:LYT0;

    invoke-virtual {v0}, LYT0;->z0()LYI0;

    move-result-object v0

    invoke-interface {v0}, LYI0;->k()Z

    move-result v0

    return v0
.end method
