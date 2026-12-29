.class public abstract LDg0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lyg1;

.field public static final b:Lyg1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "com.bumptech.glide.load.resource.gif.GifOptions.DecodeFormat"

    sget-object v1, LuM;->c:LuM;

    invoke-static {v1, v0}, Lyg1;->a(Ljava/lang/Object;Ljava/lang/String;)Lyg1;

    move-result-object v0

    sput-object v0, LDg0;->a:Lyg1;

    const-string v0, "com.bumptech.glide.load.resource.gif.GifOptions.DisableAnimation"

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v0}, Lyg1;->a(Ljava/lang/Object;Ljava/lang/String;)Lyg1;

    move-result-object v0

    sput-object v0, LDg0;->b:Lyg1;

    return-void
.end method
