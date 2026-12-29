.class public abstract LLq;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;

.field public static final b:LKq;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LEb;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LEb;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lkotlin/jvm/functions/Function1;)V

    sput-object v1, LLq;->a:LYC;

    new-instance v0, LKq;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LLq;->b:LKq;

    return-void
.end method
