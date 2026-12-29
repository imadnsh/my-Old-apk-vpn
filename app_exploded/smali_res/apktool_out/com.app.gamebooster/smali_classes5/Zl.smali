.class public final LZl;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:LJ5;

.field public final d:Lcom/ironsource/Sc;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;LJ5;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZl;->a:Ljava/lang/String;

    iput-object p2, p0, LZl;->b:Ljava/lang/String;

    iput-object p3, p0, LZl;->c:LJ5;

    new-instance p2, Lcom/ironsource/Sc;

    invoke-direct {p2, p1}, Lcom/ironsource/Sc;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, LZl;->d:Lcom/ironsource/Sc;

    invoke-static {}, Lcom/ironsource/pa;->b()Ljava/lang/String;

    move-result-object p1

    const-string p2, "generateMultipleUniqueInstanceId(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LZl;->e:Ljava/lang/String;

    return-void
.end method
