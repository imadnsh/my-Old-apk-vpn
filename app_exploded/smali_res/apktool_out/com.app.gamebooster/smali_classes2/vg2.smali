.class public abstract Lvg2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LWd;

.field public static final b:LWd;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LWd;

    sget-object v1, LKC0;->p:LRc0;

    const-string v2, "ENHANCED_NULLABILITY_ANNOTATION"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v1}, LWd;-><init>(LRc0;)V

    sput-object v0, Lvg2;->a:LWd;

    new-instance v0, LWd;

    sget-object v1, LKC0;->q:LRc0;

    const-string v2, "ENHANCED_MUTABILITY_ANNOTATION"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v1}, LWd;-><init>(LRc0;)V

    sput-object v0, Lvg2;->b:LWd;

    return-void
.end method
