.class public final LXq2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LXq2;

.field public static final b:Ljava/util/WeakHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LXq2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LXq2;->a:LXq2;

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    sput-object v0, LXq2;->b:Ljava/util/WeakHashMap;

    return-void
.end method
