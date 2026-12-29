.class public final Lcx;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lr42;

.field public final c:LRc1;

.field public final d:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lr42;LRc1;Z)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcx;->a:Ljava/lang/String;

    iput-object p2, p0, Lcx;->b:Lr42;

    iput-object p3, p0, Lcx;->c:LRc1;

    iput-boolean p4, p0, Lcx;->d:Z

    return-void
.end method
