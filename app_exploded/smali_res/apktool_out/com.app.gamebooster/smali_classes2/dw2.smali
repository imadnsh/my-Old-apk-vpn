.class public abstract Ldw2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, LYM0;->a:[LYM0;

    sget-object v0, LOM0;->a:LOM0;

    new-instance v1, Lh92;

    const/16 v2, 0x9

    invoke-direct {v1, v2}, Lh92;-><init>(I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Ldw2;->a:Ljava/lang/Object;

    return-void
.end method
