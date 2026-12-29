.class public final LnK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxL0;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function2;

.field public final b:Lkotlin/jvm/functions/Function1;

.field public final c:LwB;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;LwB;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LnK0;->a:Lkotlin/jvm/functions/Function2;

    iput-object p2, p0, LnK0;->b:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LnK0;->c:LwB;

    return-void
.end method


# virtual methods
.method public final getKey()Lkotlin/jvm/functions/Function1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getType()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget-object v0, p0, LnK0;->b:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method
