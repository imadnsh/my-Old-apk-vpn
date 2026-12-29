.class public final LaR;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LpQ1;


# instance fields
.field public final a:Ljava/lang/CharSequence;

.field public final b:I

.field public final c:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;ILkotlin/jvm/functions/Function2;)V
    .locals 1

    const-string v0, "input"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LaR;->a:Ljava/lang/CharSequence;

    iput p2, p0, LaR;->b:I

    iput-object p3, p0, LaR;->c:Lkotlin/jvm/functions/Function2;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, LZQ;

    invoke-direct {v0, p0}, LZQ;-><init>(LaR;)V

    return-object v0
.end method
