.class public abstract Lsg2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LRc0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LRc0;

    const-string v1, "kotlin.coroutines.experimental.Continuation"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lsg2;->a:LRc0;

    return-void
.end method
