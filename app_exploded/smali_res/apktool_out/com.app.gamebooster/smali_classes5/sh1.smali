.class public final Lsh1;
.super Lvh1;
.source "SourceFile"


# instance fields
.field public final a:Lkm1;


# direct methods
.method public constructor <init>(Lkm1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsh1;->a:Lkm1;

    return-void
.end method


# virtual methods
.method public final a()LiE1;
    .locals 1

    iget-object v0, p0, Lsh1;->a:Lkm1;

    check-cast v0, Lia;

    invoke-virtual {v0}, Lia;->d()LiE1;

    move-result-object v0

    return-object v0
.end method
