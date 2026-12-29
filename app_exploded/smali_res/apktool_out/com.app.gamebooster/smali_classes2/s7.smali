.class public abstract Ls7;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LXk0;

.field public static final b:LXk0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LXk0;

    sget-object v1, Lq7;->b:Lq7;

    invoke-direct {v0, v1}, LXk0;-><init>(Lkotlin/jvm/functions/Function2;)V

    sput-object v0, Ls7;->a:LXk0;

    new-instance v0, LXk0;

    sget-object v1, Lr7;->b:Lr7;

    invoke-direct {v0, v1}, LXk0;-><init>(Lkotlin/jvm/functions/Function2;)V

    sput-object v0, Ls7;->b:LXk0;

    return-void
.end method
