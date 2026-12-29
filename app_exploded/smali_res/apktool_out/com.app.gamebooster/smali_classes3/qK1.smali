.class public final LqK1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;

.field public final b:Ljava/lang/ref/WeakReference;

.field public final c:LD11;

.field public d:Lexpo/modules/kotlin/jni/JSIContext;

.field public final e:Lw11;

.field public final f:Lexpo/modules/kotlin/jni/JNIDeallocator;

.field public final g:LH9;

.field public final h:LOw2;


# direct methods
.method public constructor <init>(Lhg;Ljava/lang/ref/WeakReference;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LqK1;->a:Ljava/lang/ref/WeakReference;

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, LqK1;->b:Ljava/lang/ref/WeakReference;

    new-instance p1, LD11;

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-direct {p1, p2}, LD11;-><init>(Ljava/lang/ref/WeakReference;)V

    iput-object p1, p0, LqK1;->c:LD11;

    new-instance p1, LWF;

    invoke-direct {p1}, Ln11;-><init>()V

    iput-object p0, p1, Ln11;->a:LqK1;

    new-instance p2, Lw11;

    invoke-direct {p2, p1}, Lw11;-><init>(Ln11;)V

    iput-object p2, p0, LqK1;->e:Lw11;

    new-instance p1, Lexpo/modules/kotlin/jni/JNIDeallocator;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/jni/JNIDeallocator;-><init>(I)V

    iput-object p1, p0, LqK1;->f:Lexpo/modules/kotlin/jni/JNIDeallocator;

    new-instance p1, LH9;

    invoke-direct {p1, p0}, LH9;-><init>(LqK1;)V

    iput-object p1, p0, LqK1;->g:LH9;

    new-instance p1, LOw2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p2, p1, LOw2;->a:Ljava/lang/Object;

    iput-object p1, p0, LqK1;->h:LOw2;

    return-void
.end method


# virtual methods
.method public final a()Lexpo/modules/kotlin/jni/JSIContext;
    .locals 1

    iget-object v0, p0, LqK1;->d:Lexpo/modules/kotlin/jni/JSIContext;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "jsiContext"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method
