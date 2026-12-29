.class public final LBk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxL0;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:LIe0;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;LIe0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBk1;->a:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, LBk1;->b:LIe0;

    return-void
.end method


# virtual methods
.method public final getKey()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget-object v0, p0, LBk1;->a:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method
