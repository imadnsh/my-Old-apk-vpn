.class public final Lod1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKj1;


# instance fields
.field public final a:Lnd1;


# direct methods
.method public constructor <init>(Lnd1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lod1;->a:Lnd1;

    return-void
.end method


# virtual methods
.method public final Q()Z
    .locals 1

    iget-object v0, p0, Lod1;->a:Lnd1;

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    return v0
.end method
